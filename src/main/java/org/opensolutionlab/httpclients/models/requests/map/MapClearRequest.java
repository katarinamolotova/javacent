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
 * Map Clear Request
 */
public class MapClearRequest implements RequestModel {

    /**
     * Name of channel to clear map for
     */
    @JsonProperty("channel")
    private String channel;

    public MapClearRequest(String channel) {
        this.channel = channel;
    }

    public MapClearRequest() {
    }

    public static MapClearRequestBuilder builder() {
        return new MapClearRequestBuilder();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MapClearRequest mapClearRequest = (MapClearRequest) o;
        return Objects.equals(this.channel, mapClearRequest.channel);
    }

    @Override
    public int hashCode() {
        return Objects.hash(channel);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class MapClearRequest {\n");

        sb.append("    channel: ").append(toIndentedString(channel)).append("\n");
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

    @JsonProperty("channel")
    public void setChannel(String channel) {
        this.channel = channel;
    }

    public static class MapClearRequestBuilder {
        private String channel;

        MapClearRequestBuilder() {
        }

        @JsonProperty("channel")
        public MapClearRequestBuilder channel(String channel) {
            this.channel = channel;
            return this;
        }

        public MapClearRequest build() {
            return new MapClearRequest(
                    this.channel
            );
        }

        public String toString() {
            return "MapClearRequest.MapClearRequestBuilder(channel=" +
                   this.channel +
                   ")";
        }
    }
}
