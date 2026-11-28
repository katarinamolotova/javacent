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
 * Map Read State Request
 */
public class MapReadStateRequest implements RequestModel {

    /**
     * Name of channel to read map state from
     */
    @JsonProperty("channel")
    private String channel;

    /**
     * Cursor string from the previous read
     */
    @JsonProperty("cursor")
    private String cursor;

    /**
     * Limit of entries to return
     */
    @JsonProperty("limit")
    private Integer limit;

    /**
     * Key to start reading from
     */
    @JsonProperty("key")
    private String key;

    /**
     * Read in ascending order
     */
    @JsonProperty("asc")
    private Boolean asc;

    /**
     * Revision offset to start reading from
     */
    @JsonProperty("revision_offset")
    private Long revisionOffset;

    /**
     * Revision epoch to start reading from
     */
    @JsonProperty("revision_epoch")
    private String revisionEpoch;

    public MapReadStateRequest(
            String channel,
            String cursor,
            Integer limit,
            String key,
            Boolean asc,
            Long revisionOffset,
            String revisionEpoch
    ) {
        this.channel = channel;
        this.cursor = cursor;
        this.limit = limit;
        this.key = key;
        this.asc = asc;
        this.revisionOffset = revisionOffset;
        this.revisionEpoch = revisionEpoch;
    }

    public MapReadStateRequest() {
    }

    public static MapReadStateRequestBuilder builder() {
        return new MapReadStateRequestBuilder();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MapReadStateRequest mapReadStateRequest = (MapReadStateRequest) o;
        return Objects.equals(this.channel, mapReadStateRequest.channel) &&
               Objects.equals(this.cursor, mapReadStateRequest.cursor) &&
               Objects.equals(this.limit, mapReadStateRequest.limit) &&
               Objects.equals(this.key, mapReadStateRequest.key) &&
               Objects.equals(this.asc, mapReadStateRequest.asc) &&
               Objects.equals(this.revisionOffset, mapReadStateRequest.revisionOffset) &&
               Objects.equals(this.revisionEpoch, mapReadStateRequest.revisionEpoch);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                channel,
                cursor,
                limit,
                key,
                asc,
                revisionOffset,
                revisionEpoch
        );
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class MapReadStateRequest {\n");

        sb.append("    channel: ").append(toIndentedString(channel)).append("\n");
        sb.append("    cursor: ").append(toIndentedString(cursor)).append("\n");
        sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
        sb.append("    key: ").append(toIndentedString(key)).append("\n");
        sb.append("    asc: ").append(toIndentedString(asc)).append("\n");
        sb.append("    revisionOffset: ").append(toIndentedString(revisionOffset)).append("\n");
        sb.append("    revisionEpoch: ").append(toIndentedString(revisionEpoch)).append("\n");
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

    public String getCursor() {
        return this.cursor;
    }

    public Integer getLimit() {
        return this.limit;
    }

    public String getKey() {
        return this.key;
    }

    public Boolean getAsc() {
        return this.asc;
    }

    public Long getRevisionOffset() {
        return this.revisionOffset;
    }

    public String getRevisionEpoch() {
        return this.revisionEpoch;
    }

    @JsonProperty("channel")
    public void setChannel(String channel) {
        this.channel = channel;
    }

    @JsonProperty("cursor")
    public void setCursor(String cursor) {
        this.cursor = cursor;
    }

    @JsonProperty("limit")
    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    @JsonProperty("key")
    public void setKey(String key) {
        this.key = key;
    }

    @JsonProperty("asc")
    public void setAsc(Boolean asc) {
        this.asc = asc;
    }

    @JsonProperty("revision_offset")
    public void setRevisionOffset(Long revisionOffset) {
        this.revisionOffset = revisionOffset;
    }

    @JsonProperty("revision_epoch")
    public void setRevisionEpoch(String revisionEpoch) {
        this.revisionEpoch = revisionEpoch;
    }

    public static class MapReadStateRequestBuilder {
        private String channel;
        private String cursor;
        private Integer limit;
        private String key;
        private Boolean asc;
        private Long revisionOffset;
        private String revisionEpoch;

        MapReadStateRequestBuilder() {
        }

        @JsonProperty("channel")
        public MapReadStateRequestBuilder channel(String channel) {
            this.channel = channel;
            return this;
        }

        @JsonProperty("cursor")
        public MapReadStateRequestBuilder cursor(String cursor) {
            this.cursor = cursor;
            return this;
        }

        @JsonProperty("limit")
        public MapReadStateRequestBuilder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        @JsonProperty("key")
        public MapReadStateRequestBuilder key(String key) {
            this.key = key;
            return this;
        }

        @JsonProperty("asc")
        public MapReadStateRequestBuilder asc(Boolean asc) {
            this.asc = asc;
            return this;
        }

        @JsonProperty("revision_offset")
        public MapReadStateRequestBuilder revisionOffset(Long revisionOffset) {
            this.revisionOffset = revisionOffset;
            return this;
        }

        @JsonProperty("revision_epoch")
        public MapReadStateRequestBuilder revisionEpoch(String revisionEpoch) {
            this.revisionEpoch = revisionEpoch;
            return this;
        }

        public MapReadStateRequest build() {
            return new MapReadStateRequest(
                    this.channel,
                    this.cursor,
                    this.limit,
                    this.key,
                    this.asc,
                    this.revisionOffset,
                    this.revisionEpoch
            );
        }

        public String toString() {
            return "MapReadStateRequest.MapReadStateRequestBuilder(channel=" +
                   this.channel +
                   ", cursor=" +
                   this.cursor +
                   ", limit=" +
                   this.limit +
                   ", key=" +
                   this.key +
                   ", asc=" +
                   this.asc +
                   ", revisionOffset=" +
                   this.revisionOffset +
                   ", revisionEpoch=" +
                   this.revisionEpoch +
                   ")";
        }
    }
}
