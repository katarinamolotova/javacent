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

import java.util.Objects;

/**
 * Map Remove Request
 */
public class MapRemoveRequest implements RequestModel {

    /**
     * Name of channel to remove from
     */
    @JsonProperty("channel")
    private String channel;

    /**
     * Key to remove from the map
     */
    @JsonProperty("key")
    private String key;

    /**
     * Optional idempotency key to drop duplicate publications upon retries. It acts per channel.
     */
    @JsonProperty("idempotency_key")
    private String idempotencyKey;

    public MapRemoveRequest(
            String channel,
            String key,
            String idempotencyKey
    ) {
        this.channel = channel;
        this.key = key;
        this.idempotencyKey = idempotencyKey;
    }

    public MapRemoveRequest() {
    }

    public static MapRemoveRequestBuilder builder() {
        return new MapRemoveRequestBuilder();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MapRemoveRequest mapRemoveRequest = (MapRemoveRequest) o;
        return Objects.equals(this.channel, mapRemoveRequest.channel) &&
               Objects.equals(this.key, mapRemoveRequest.key) &&
               Objects.equals(this.idempotencyKey, mapRemoveRequest.idempotencyKey);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                channel,
                key,
                idempotencyKey
        );
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class MapRemoveRequest {\n");

        sb.append("    channel: ").append(toIndentedString(channel)).append("\n");
        sb.append("    key: ").append(toIndentedString(key)).append("\n");
        sb.append("    idempotencyKey: ").append(toIndentedString(idempotencyKey)).append("\n");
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

    public String getIdempotencyKey() {
        return this.idempotencyKey;
    }

    @JsonProperty("channel")
    public void setChannel(String channel) {
        this.channel = channel;
    }

    @JsonProperty("key")
    public void setKey(String key) {
        this.key = key;
    }

    @JsonProperty("idempotency_key")
    public void setIdempotencyKey(String idempotencyKey) {
        this.idempotencyKey = idempotencyKey;
    }

    public static class MapRemoveRequestBuilder {
        private String channel;
        private String key;
        private String idempotencyKey;

        MapRemoveRequestBuilder() {
        }

        @JsonProperty("channel")
        public MapRemoveRequestBuilder channel(String channel) {
            this.channel = channel;
            return this;
        }

        @JsonProperty("key")
        public MapRemoveRequestBuilder key(String key) {
            this.key = key;
            return this;
        }

        @JsonProperty("idempotency_key")
        public MapRemoveRequestBuilder idempotencyKey(String idempotencyKey) {
            this.idempotencyKey = idempotencyKey;
            return this;
        }

        public MapRemoveRequest build() {
            return new MapRemoveRequest(
                    this.channel,
                    this.key,
                    this.idempotencyKey
            );
        }

        public String toString() {
            return "MapRemoveRequest.MapRemoveRequestBuilder(channel=" +
                   this.channel +
                   ", key=" +
                   this.key +
                   ", idempotencyKey=" +
                   this.idempotencyKey +
                   ")";
        }
    }
}
