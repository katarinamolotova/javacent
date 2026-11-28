/*
 * Copyright 2024 Molotova Katerina, Kukhtachev Mikhail.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.opensolutionlab.httpclients.models.requests.map;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.opensolutionlab.httpclients.models.requests.RequestModel;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Map Publish Request
 */
public class MapPublishRequest implements RequestModel {

    /**
     * Name of channel to publish into
     */
    @JsonProperty("channel")
    private String channel;

    /**
     * Key to publish into the map
     */
    @JsonProperty("key")
    private String key;

    /**
     * Custom JSON data to store by the key
     */
    @JsonProperty("data")
    private Object data;

    /**
     * Custom binary data to store by the key encoded to base64
     */
    @JsonProperty("b64data")
    private String b64data;

    /**
     * Custom JSON data to store in the stream
     */
    @JsonProperty("stream_data")
    private Object streamData;

    /**
     * Custom binary data to store in the stream encoded to base64
     */
    @JsonProperty("b64stream_data")
    private String b64streamData;

    /**
     * Publication tags - map with arbitrary string keys and values which is attached to publication and will be delivered to clients
     */
    @JsonProperty("tags")
    private Map<String, String> tags;

    /**
     * Optional idempotency key to drop duplicate publications upon retries. It acts per channel.
     */
    @JsonProperty("idempotency_key")
    private String idempotencyKey;

    /**
     * When set to true tells Centrifugo to construct delta update if possible when broadcasting message to subscribers.
     */
    @JsonProperty("delta")
    private Boolean delta;

    /**
     * Optional version of publication.
     */
    @JsonProperty("version")
    private Long version;

    /**
     * Optional version epoch of publication. Requires version to be set.
     */
    @JsonProperty("version_epoch")
    private String versionEpoch;

    /**
     * Optional score used for sorting map entries
     */
    @JsonProperty("score")
    private Long score;

    /**
     * Key mode: "if_new", "if_old" or "upsert"
     */
    @JsonProperty("key_mode")
    private String keyMode;

    public MapPublishRequest(
            String channel,
            String key,
            Object data,
            String b64data,
            Object streamData,
            String b64streamData,
            Map<String, String> tags,
            String idempotencyKey,
            Boolean delta,
            Long version,
            String versionEpoch,
            Long score,
            String keyMode
    ) {
        this.channel = channel;
        this.key = key;
        this.data = data;
        this.b64data = b64data;
        this.streamData = streamData;
        this.b64streamData = b64streamData;
        this.tags = tags;
        this.idempotencyKey = idempotencyKey;
        this.delta = delta;
        this.version = version;
        this.versionEpoch = versionEpoch;
        this.score = score;
        this.keyMode = keyMode;
    }

    public MapPublishRequest() {
    }

    public static MapPublishRequestBuilder builder() {
        return new MapPublishRequestBuilder();
    }

    public MapPublishRequest putTagsItem(String key, String tagsItem) {

        if (this.tags == null) {
            this.tags = new HashMap<String, String>();
        }

        this.tags.put(key, tagsItem);
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MapPublishRequest mapPublishRequest = (MapPublishRequest) o;
        return Objects.equals(this.channel, mapPublishRequest.channel) &&
               Objects.equals(this.key, mapPublishRequest.key) &&
               Objects.equals(this.data, mapPublishRequest.data) &&
               Objects.equals(this.b64data, mapPublishRequest.b64data) &&
               Objects.equals(this.streamData, mapPublishRequest.streamData) &&
               Objects.equals(this.b64streamData, mapPublishRequest.b64streamData) &&
               Objects.equals(this.tags, mapPublishRequest.tags) &&
               Objects.equals(this.idempotencyKey, mapPublishRequest.idempotencyKey) &&
               Objects.equals(this.delta, mapPublishRequest.delta) &&
               Objects.equals(this.version, mapPublishRequest.version) &&
               Objects.equals(this.versionEpoch, mapPublishRequest.versionEpoch) &&
               Objects.equals(this.score, mapPublishRequest.score) &&
               Objects.equals(this.keyMode, mapPublishRequest.keyMode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                channel,
                key,
                data,
                b64data,
                streamData,
                b64streamData,
                tags,
                idempotencyKey,
                delta,
                version,
                versionEpoch,
                score,
                keyMode
        );
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class MapPublishRequest {\n");

        sb.append("    channel: ").append(toIndentedString(channel)).append("\n");
        sb.append("    key: ").append(toIndentedString(key)).append("\n");
        sb.append("    data: ").append(toIndentedString(data)).append("\n");
        sb.append("    b64data: ").append(toIndentedString(b64data)).append("\n");
        sb.append("    streamData: ").append(toIndentedString(streamData)).append("\n");
        sb.append("    b64streamData: ").append(toIndentedString(b64streamData)).append("\n");
        sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
        sb.append("    idempotencyKey: ").append(toIndentedString(idempotencyKey)).append("\n");
        sb.append("    delta: ").append(toIndentedString(delta)).append("\n");
        sb.append("    version: ").append(toIndentedString(version)).append("\n");
        sb.append("    versionEpoch: ").append(toIndentedString(versionEpoch)).append("\n");
        sb.append("    score: ").append(toIndentedString(score)).append("\n");
        sb.append("    keyMode: ").append(toIndentedString(keyMode)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }

    public String getChannel() {
        return this.channel;
    }

    public String getKey() {
        return this.key;
    }

    public Object getData() {
        return this.data;
    }

    public String getB64data() {
        return this.b64data;
    }

    public Object getStreamData() {
        return this.streamData;
    }

    public String getB64streamData() {
        return this.b64streamData;
    }

    public Map<String, String> getTags() {
        return this.tags;
    }

    public String getIdempotencyKey() {
        return this.idempotencyKey;
    }

    public Boolean getDelta() {
        return this.delta;
    }

    public Long getVersion() {
        return this.version;
    }

    public String getVersionEpoch() {
        return this.versionEpoch;
    }

    public Long getScore() {
        return this.score;
    }

    public String getKeyMode() {
        return this.keyMode;
    }

    @JsonProperty("channel")
    public void setChannel(String channel) {
        this.channel = channel;
    }

    @JsonProperty("key")
    public void setKey(String key) {
        this.key = key;
    }

    @JsonProperty("data")
    public void setData(Object data) {
        this.data = data;
    }

    @JsonProperty("b64data")
    public void setB64data(String b64data) {
        this.b64data = b64data;
    }

    @JsonProperty("stream_data")
    public void setStreamData(Object streamData) {
        this.streamData = streamData;
    }

    @JsonProperty("b64stream_data")
    public void setB64streamData(String b64streamData) {
        this.b64streamData = b64streamData;
    }

    @JsonProperty("tags")
    public void setTags(Map<String, String> tags) {
        this.tags = tags;
    }

    @JsonProperty("idempotency_key")
    public void setIdempotencyKey(String idempotencyKey) {
        this.idempotencyKey = idempotencyKey;
    }

    @JsonProperty("delta")
    public void setDelta(Boolean delta) {
        this.delta = delta;
    }

    @JsonProperty("version")
    public void setVersion(Long version) {
        this.version = version;
    }

    @JsonProperty("version_epoch")
    public void setVersionEpoch(String versionEpoch) {
        this.versionEpoch = versionEpoch;
    }

    @JsonProperty("score")
    public void setScore(Long score) {
        this.score = score;
    }

    @JsonProperty("key_mode")
    public void setKeyMode(String keyMode) {
        this.keyMode = keyMode;
    }

    public static class MapPublishRequestBuilder {
        private String channel;
        private String key;
        private Object data;
        private String b64data;
        private Object streamData;
        private String b64streamData;
        private Map<String, String> tags;
        private String idempotencyKey;
        private Boolean delta;
        private Long version;
        private String versionEpoch;
        private Long score;
        private String keyMode;

        MapPublishRequestBuilder() {
        }

        @JsonProperty("channel")
        public MapPublishRequestBuilder channel(String channel) {
            this.channel = channel;
            return this;
        }

        @JsonProperty("key")
        public MapPublishRequestBuilder key(String key) {
            this.key = key;
            return this;
        }

        @JsonProperty("data")
        public MapPublishRequestBuilder data(Object data) {
            this.data = data;
            return this;
        }

        @JsonProperty("b64data")
        public MapPublishRequestBuilder b64data(String b64data) {
            this.b64data = b64data;
            return this;
        }

        @JsonProperty("stream_data")
        public MapPublishRequestBuilder streamData(Object streamData) {
            this.streamData = streamData;
            return this;
        }

        @JsonProperty("b64stream_data")
        public MapPublishRequestBuilder b64streamData(String b64streamData) {
            this.b64streamData = b64streamData;
            return this;
        }

        @JsonProperty("tags")
        public MapPublishRequestBuilder tags(Map<String, String> tags) {
            this.tags = tags;
            return this;
        }

        @JsonProperty("idempotency_key")
        public MapPublishRequestBuilder idempotencyKey(String idempotencyKey) {
            this.idempotencyKey = idempotencyKey;
            return this;
        }

        @JsonProperty("delta")
        public MapPublishRequestBuilder delta(Boolean delta) {
            this.delta = delta;
            return this;
        }

        @JsonProperty("version")
        public MapPublishRequestBuilder version(Long version) {
            this.version = version;
            return this;
        }

        @JsonProperty("version_epoch")
        public MapPublishRequestBuilder versionEpoch(String versionEpoch) {
            this.versionEpoch = versionEpoch;
            return this;
        }

        @JsonProperty("score")
        public MapPublishRequestBuilder score(Long score) {
            this.score = score;
            return this;
        }

        @JsonProperty("key_mode")
        public MapPublishRequestBuilder keyMode(String keyMode) {
            this.keyMode = keyMode;
            return this;
        }

        public MapPublishRequest build() {
            return new MapPublishRequest(
                    this.channel,
                    this.key,
                    this.data,
                    this.b64data,
                    this.streamData,
                    this.b64streamData,
                    this.tags,
                    this.idempotencyKey,
                    this.delta,
                    this.version,
                    this.versionEpoch,
                    this.score,
                    this.keyMode
            );
        }

        public String toString() {
            return "MapPublishRequest.MapPublishRequestBuilder(channel=" +
                   this.channel +
                   ", key=" +
                   this.key +
                   ", data=" +
                   this.data +
                   ", b64data=" +
                   this.b64data +
                   ", streamData=" +
                   this.streamData +
                   ", b64streamData=" +
                   this.b64streamData +
                   ", tags=" +
                   this.tags +
                   ", idempotencyKey=" +
                   this.idempotencyKey +
                   ", delta=" +
                   this.delta +
                   ", version=" +
                   this.version +
                   ", versionEpoch=" +
                   this.versionEpoch +
                   ", score=" +
                   this.score +
                   ", keyMode=" +
                   this.keyMode +
                   ")";
        }
    }
}
