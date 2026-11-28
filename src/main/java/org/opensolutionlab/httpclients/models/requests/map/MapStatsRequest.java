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
 * Map Stats Request
 */
public class MapStatsRequest implements RequestModel {

    /**
     * Name of channel to get map stats for
     */
    @JsonProperty("channel")
    private String channel;

    public MapStatsRequest(String channel) {
        this.channel = channel;
    }

    public MapStatsRequest() {
    }

    public static MapStatsRequestBuilder builder() {
        return new MapStatsRequestBuilder();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MapStatsRequest mapStatsRequest = (MapStatsRequest) o;
        return Objects.equals(this.channel, mapStatsRequest.channel);
    }

    @Override
    public int hashCode() {
        return Objects.hash(channel);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class MapStatsRequest {\n");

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

    public static class MapStatsRequestBuilder {
        private String channel;

        MapStatsRequestBuilder() {
        }

        @JsonProperty("channel")
        public MapStatsRequestBuilder channel(String channel) {
            this.channel = channel;
            return this;
        }

        public MapStatsRequest build() {
            return new MapStatsRequest(
                    this.channel
            );
        }

        public String toString() {
            return "MapStatsRequest.MapStatsRequestBuilder(channel=" +
                   this.channel +
                   ")";
        }
    }
}
