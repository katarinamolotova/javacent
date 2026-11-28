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
 * Map Read Stream Request
 */
public class MapReadStreamRequest implements RequestModel {

    /**
     * Name of channel to read map stream from
     */
    @JsonProperty("channel")
    private String channel;

    /**
     * Stream offset to start reading from
     */
    @JsonProperty("since_offset")
    private Long sinceOffset;

    /**
     * Stream epoch to start reading from
     */
    @JsonProperty("since_epoch")
    private String sinceEpoch;

    /**
     * Limit of entries to return
     */
    @JsonProperty("limit")
    private Integer limit;

    /**
     * Read in reverse order
     */
    @JsonProperty("reverse")
    private Boolean reverse;

    public MapReadStreamRequest(
            String channel,
            Long sinceOffset,
            String sinceEpoch,
            Integer limit,
            Boolean reverse
    ) {
        this.channel = channel;
        this.sinceOffset = sinceOffset;
        this.sinceEpoch = sinceEpoch;
        this.limit = limit;
        this.reverse = reverse;
    }

    public MapReadStreamRequest() {
    }

    public static MapReadStreamRequestBuilder builder() {
        return new MapReadStreamRequestBuilder();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MapReadStreamRequest mapReadStreamRequest = (MapReadStreamRequest) o;
        return Objects.equals(this.channel, mapReadStreamRequest.channel) &&
               Objects.equals(this.sinceOffset, mapReadStreamRequest.sinceOffset) &&
               Objects.equals(this.sinceEpoch, mapReadStreamRequest.sinceEpoch) &&
               Objects.equals(this.limit, mapReadStreamRequest.limit) &&
               Objects.equals(this.reverse, mapReadStreamRequest.reverse);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                channel,
                sinceOffset,
                sinceEpoch,
                limit,
                reverse
        );
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class MapReadStreamRequest {\n");

        sb.append("    channel: ").append(toIndentedString(channel)).append("\n");
        sb.append("    sinceOffset: ").append(toIndentedString(sinceOffset)).append("\n");
        sb.append("    sinceEpoch: ").append(toIndentedString(sinceEpoch)).append("\n");
        sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
        sb.append("    reverse: ").append(toIndentedString(reverse)).append("\n");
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

    public Long getSinceOffset() {
        return this.sinceOffset;
    }

    public String getSinceEpoch() {
        return this.sinceEpoch;
    }

    public Integer getLimit() {
        return this.limit;
    }

    public Boolean getReverse() {
        return this.reverse;
    }

    @JsonProperty("channel")
    public void setChannel(String channel) {
        this.channel = channel;
    }

    @JsonProperty("since_offset")
    public void setSinceOffset(Long sinceOffset) {
        this.sinceOffset = sinceOffset;
    }

    @JsonProperty("since_epoch")
    public void setSinceEpoch(String sinceEpoch) {
        this.sinceEpoch = sinceEpoch;
    }

    @JsonProperty("limit")
    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    @JsonProperty("reverse")
    public void setReverse(Boolean reverse) {
        this.reverse = reverse;
    }

    public static class MapReadStreamRequestBuilder {
        private String channel;
        private Long sinceOffset;
        private String sinceEpoch;
        private Integer limit;
        private Boolean reverse;

        MapReadStreamRequestBuilder() {
        }

        @JsonProperty("channel")
        public MapReadStreamRequestBuilder channel(String channel) {
            this.channel = channel;
            return this;
        }

        @JsonProperty("since_offset")
        public MapReadStreamRequestBuilder sinceOffset(Long sinceOffset) {
            this.sinceOffset = sinceOffset;
            return this;
        }

        @JsonProperty("since_epoch")
        public MapReadStreamRequestBuilder sinceEpoch(String sinceEpoch) {
            this.sinceEpoch = sinceEpoch;
            return this;
        }

        @JsonProperty("limit")
        public MapReadStreamRequestBuilder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        @JsonProperty("reverse")
        public MapReadStreamRequestBuilder reverse(Boolean reverse) {
            this.reverse = reverse;
            return this;
        }

        public MapReadStreamRequest build() {
            return new MapReadStreamRequest(
                    this.channel,
                    this.sinceOffset,
                    this.sinceEpoch,
                    this.limit,
                    this.reverse
            );
        }

        public String toString() {
            return "MapReadStreamRequest.MapReadStreamRequestBuilder(channel=" +
                   this.channel +
                   ", sinceOffset=" +
                   this.sinceOffset +
                   ", sinceEpoch=" +
                   this.sinceEpoch +
                   ", limit=" +
                   this.limit +
                   ", reverse=" +
                   this.reverse +
                   ")";
        }
    }
}
