package org.opensolutionlab.httpclients;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.opensolutionlab.httpclients.models.requests.FilterNode;
import org.opensolutionlab.httpclients.models.requests.connection_management.DisconnectRequest;
import org.opensolutionlab.httpclients.models.requests.connection_management.RefreshRequest;
import org.opensolutionlab.httpclients.models.requests.connection_management.SubscribeRequest;
import org.opensolutionlab.httpclients.models.requests.batch.Command;
import org.opensolutionlab.httpclients.models.requests.connection_management.UnsubscribeRequest;
import org.opensolutionlab.httpclients.models.requests.map.MapPublishRequest;
import org.opensolutionlab.httpclients.models.requests.publication.BroadcastRequest;
import org.opensolutionlab.httpclients.models.requests.publication.PublishRequest;
import org.opensolutionlab.httpclients.models.requests.push_notification.DeviceListRequest;
import org.opensolutionlab.httpclients.models.requests.push_notification.DeviceTopicUpdateRequest;
import org.opensolutionlab.httpclients.models.requests.push_notification.PushNotification;
import org.opensolutionlab.httpclients.models.requests.push_notification.PushRecipient;
import org.opensolutionlab.httpclients.models.requests.push_notification.WebPushPushNotification;
import org.opensolutionlab.httpclients.models.requests.shared_poll.SharedPollPublishRequest;
import org.opensolutionlab.httpclients.models.requests.stats.ConnectionsRequest;
import org.opensolutionlab.httpclients.models.responses.Error;
import org.opensolutionlab.httpclients.models.responses.results.batch.Reply;
import org.opensolutionlab.httpclients.models.responses.results.map.MapEntry;
import org.opensolutionlab.httpclients.models.responses.results.map.MapReadStateResult;
import org.opensolutionlab.httpclients.models.responses.results.map.MapStatsResult;
import org.opensolutionlab.httpclients.models.responses.results.push_notification.Device;
import org.opensolutionlab.httpclients.models.responses.results.stats.connections.ConnectionInfo;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ModelSerializationTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void filterNodeAndAllUsersSerialize() throws Exception {
        final FilterNode filter = FilterNode.builder()
                .op("and")
                .nodes(Arrays.asList(
                        FilterNode.builder().cmp("eq").key("region").val("eu").build(),
                        FilterNode.builder().cmp("in").key("tier").vals(Arrays.asList("a", "b")).build()
                ))
                .build();

        final SubscribeRequest request = SubscribeRequest.builder()
                .channel("chat")
                .user("u1")
                .allUsers(false)
                .labelFilter(filter)
                .build();

        final JsonNode json = mapper.readTree(mapper.writeValueAsString(request));

        assertFalse(json.get("all_users").asBoolean());
        assertEquals("and", json.get("label_filter").get("op").asText());
        assertEquals("eq", json.at("/label_filter/nodes/0/cmp").asText());
        assertEquals("eu", json.at("/label_filter/nodes/0/val").asText());
        assertEquals("in", json.at("/label_filter/nodes/1/cmp").asText());
        assertEquals("b", json.at("/label_filter/nodes/1/vals/1").asText());
    }

    @Test
    void allFilterRequestsExposeLabelFilter() throws Exception {
        final FilterNode filter = FilterNode.builder().op("or").build();

        final JsonNode unsubscribe = mapper.readTree(mapper.writeValueAsString(
                UnsubscribeRequest.builder().channel("c").user("u").labelFilter(filter).build()));
        final JsonNode disconnect = mapper.readTree(mapper.writeValueAsString(
                DisconnectRequest.builder().user("u").labelFilter(filter).build()));
        final JsonNode refresh = mapper.readTree(mapper.writeValueAsString(
                RefreshRequest.builder().user("u").labelFilter(filter).build()));
        final JsonNode connections = mapper.readTree(mapper.writeValueAsString(
                ConnectionsRequest.builder().user("u").labelFilter(filter).build()));

        assertEquals("or", unsubscribe.at("/label_filter/op").asText());
        assertEquals("or", disconnect.at("/label_filter/op").asText());
        assertEquals("or", refresh.at("/label_filter/op").asText());
        assertEquals("or", connections.at("/label_filter/op").asText());
    }

    @Test
    void publicationVersionAndConnectionInfoSerialize() throws Exception {
        final PublishRequest<Object> request = PublishRequest.builder()
                .channel("c")
                .data(Collections.singletonMap("v", 1))
                .version(7L)
                .versionEpoch("e1")
                .build();

        final JsonNode json = mapper.readTree(mapper.writeValueAsString(request));
        assertEquals(7L, json.get("version").asLong());
        assertEquals("e1", json.get("version_epoch").asText());

        final BroadcastRequest<Object> broadcast = BroadcastRequest.builder()
                .channels(Collections.singletonList("c"))
                .data("d")
                .version(8L)
                .versionEpoch("e2")
                .build();
        final JsonNode broadcastJson = mapper.readTree(mapper.writeValueAsString(broadcast));
        assertEquals(8L, broadcastJson.get("version").asLong());
        assertEquals("e2", broadcastJson.get("version_epoch").asText());

        final ConnectionInfo info = new ConnectionInfo();
        info.setAppName("app");
        info.setConnectedAtMs(Long.MAX_VALUE);
        info.setPingPongLatencyMs(15L);
        info.setLabels(Collections.singletonMap("tier", "gold"));

        final JsonNode infoJson = mapper.readTree(mapper.writeValueAsString(info));
        assertEquals(Long.MAX_VALUE, infoJson.get("connected_at_ms").asLong());
        assertEquals(15L, infoJson.get("ping_pong_latency_ms").asLong());
        assertEquals("gold", infoJson.get("labels").get("tier").asText());
    }

    @Test
    void mapPublishRequestSerializesAndMapEntryDeserializes() throws Exception {
        final MapPublishRequest request = MapPublishRequest.builder()
                .channel("map:c")
                .key("k1")
                .data(Collections.singletonMap("v", 1))
                .streamData(Collections.singletonMap("s", 2))
                .tags(Collections.singletonMap("t", "x"))
                .version(Long.MAX_VALUE)
                .versionEpoch("e")
                .score(10L)
                .keyMode("if_new")
                .build();

        final JsonNode json = mapper.readTree(mapper.writeValueAsString(request));
        assertEquals("map:c", json.get("channel").asText());
        assertEquals(Long.MAX_VALUE, json.get("version").asLong());
        assertEquals("e", json.get("version_epoch").asText());
        assertEquals(10L, json.get("score").asLong());
        assertEquals("if_new", json.get("key_mode").asText());
        assertEquals(2, json.at("/stream_data/s").asInt());
        assertEquals("x", json.at("/tags/t").asText());

        final MapEntry entry = mapper.readValue(
                "{\"key\":\"k1\",\"data\":{\"v\":1},\"tags\":{\"t\":\"x\"},\"offset\":5,\"score\":10,\"removed\":false,\"time\":123}",
                MapEntry.class
        );
        assertEquals("k1", entry.getKey());
        assertEquals(5L, entry.getOffset().longValue());
        assertEquals(10L, entry.getScore().longValue());
        assertEquals(123L, entry.getTime().longValue());

        final MapEntry big = mapper.readValue(
                "{\"key\":\"k2\",\"offset\":9223372036854775807,\"score\":9223372036854775807,\"time\":9223372036854775807}",
                MapEntry.class
        );
        assertEquals(Long.MAX_VALUE, big.getOffset().longValue());
        assertEquals(Long.MAX_VALUE, big.getScore().longValue());
        assertEquals(Long.MAX_VALUE, big.getTime().longValue());

        final MapReadStateResult state = mapper.readValue(
                "{\"entries\":[{\"key\":\"k1\",\"offset\":1}],\"offset\":1,\"epoch\":\"e\",\"cursor\":\"c\"}",
                MapReadStateResult.class
        );
        assertEquals(1, state.getEntries().size());
        assertEquals("k1", state.getEntries().get(0).getKey());

        final MapStatsResult stats = mapper.readValue("{\"num_keys\":1}", MapStatsResult.class);
        assertEquals(1, stats.getNumKeys().intValue());
    }

    @Test
    void sharedPollPublishRequestSerializes() throws Exception {
        final SharedPollPublishRequest request = SharedPollPublishRequest.builder()
                .channel("poll:c")
                .key("k")
                .data(Collections.singletonMap("v", 1))
                .version(Long.MAX_VALUE)
                .epoch("e")
                .build();

        final JsonNode json = mapper.readTree(mapper.writeValueAsString(request));
        assertEquals("poll:c", json.get("channel").asText());
        assertEquals("k", json.get("key").asText());
        assertEquals(Long.MAX_VALUE, json.get("version").asLong());
        assertEquals("e", json.get("epoch").asText());
    }

    @Test
    void pushDeviceAndErrorFieldsSerialize() throws Exception {
        final WebPushPushNotification webpush = WebPushPushNotification.builder()
                .headers(Collections.singletonMap("Urgency", "high"))
                .payload(Collections.singletonMap("title", "Hi"))
                .build();

        final PushNotification notification = PushNotification.builder()
                .webpush(webpush)
                .build();

        final JsonNode json = mapper.readTree(mapper.writeValueAsString(notification));
        assertEquals("high", json.at("/webpush/headers/Urgency").asText());
        assertEquals("Hi", json.at("/webpush/payload/title").asText());

        final PushRecipient recipient = PushRecipient.builder()
                .webpushTokens(Collections.singletonList("token"))
                .build();
        final JsonNode recipientJson = mapper.readTree(mapper.writeValueAsString(recipient));
        assertEquals("token", recipientJson.at("/webpush_tokens/0").asText());

        final Error error = mapper.readValue(
                "{\"code\":111,\"message\":\"too many requests\",\"temporary\":true}",
                Error.class
        );
        assertEquals(Boolean.TRUE, error.getTemporary());

        final Error serializedError = new Error(111L, "too many requests", true);
        final JsonNode errorJson = mapper.readTree(mapper.writeValueAsString(serializedError));
        assertTrue(errorJson.get("temporary").asBoolean());

        final Device device = new Device();
        device.setWebpushKeys("{\"p256dh\":\"key\"}");
        final JsonNode deviceJson = mapper.readTree(mapper.writeValueAsString(device));
        assertEquals("{\"p256dh\":\"key\"}", deviceJson.get("webpush_keys").asText());

        final DeviceListRequest listRequest = DeviceListRequest.builder()
                .includeWebpushKeys(true)
                .build();
        final JsonNode listJson = mapper.readTree(mapper.writeValueAsString(listRequest));
        assertTrue(listJson.get("include_webpush_keys").asBoolean());

        final DeviceTopicUpdateRequest topicUpdate = DeviceTopicUpdateRequest.builder()
                .deviceId("d1")
                .op("add")
                .topics(Collections.singletonList("t1"))
                .user("u1")
                .build();
        final JsonNode topicJson = mapper.readTree(mapper.writeValueAsString(topicUpdate));
        assertEquals("u1", topicJson.get("user").asText());
    }

    @Test
    void batchCommandAndReplySupportMapFields() throws Exception {
        final Command command = Command.builder()
                .mapPublish(MapPublishRequest.builder().channel("map:c").key("k").data("v").build())
                .sharedPollPublish(SharedPollPublishRequest.builder().channel("poll:c").key("k").version(1L).build())
                .build();

        final JsonNode json = mapper.readTree(mapper.writeValueAsString(command));
        assertEquals("map:c", json.at("/map_publish/channel").asText());
        assertEquals("poll:c", json.at("/shared_poll_publish/channel").asText());

        final Reply reply = mapper.readValue(
                "{\"id\":1,\"map_publish\":{\"offset\":5,\"epoch\":\"e\"},\"shared_poll_publish\":{}}",
                Reply.class
        );
        assertEquals(5L, reply.getMapPublish().getOffset().longValue());
        assertEquals("e", reply.getMapPublish().getEpoch());
        assertNotNull(reply.getSharedPollPublish());
    }
}
