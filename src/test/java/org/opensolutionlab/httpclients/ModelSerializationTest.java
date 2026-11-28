package org.opensolutionlab.httpclients;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.opensolutionlab.httpclients.models.requests.FilterNode;
import org.opensolutionlab.httpclients.models.requests.connection_management.DisconnectRequest;
import org.opensolutionlab.httpclients.models.requests.connection_management.RefreshRequest;
import org.opensolutionlab.httpclients.models.requests.connection_management.SubscribeRequest;
import org.opensolutionlab.httpclients.models.requests.connection_management.UnsubscribeRequest;
import org.opensolutionlab.httpclients.models.requests.publication.BroadcastRequest;
import org.opensolutionlab.httpclients.models.requests.publication.PublishRequest;
import org.opensolutionlab.httpclients.models.requests.stats.ConnectionsRequest;
import org.opensolutionlab.httpclients.models.responses.results.stats.connections.ConnectionInfo;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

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
}
