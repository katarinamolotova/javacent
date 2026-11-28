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

package org.opensolutionlab.httpclients.models.requests.shared_poll;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.opensolutionlab.httpclients.models.requests.RequestModel;

import java.util.Objects;

/**
 * Shared Poll Publish Request
 */
public class SharedPollPublishRequest implements RequestModel {

    /**
     * Name of channel to publish into
     */
    @JsonProperty("channel")
    private String channel;

    /**
     * Key to publish into the shared poll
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
     * Optional version of publication
     */
    @JsonProperty("version")
    private Long version;

    /**
     * Optional version epoch of publication
     */
    @JsonProperty("epoch")
    private String epoch;

    public SharedPollPublishRequest(
            String channel,
            String key,
            Object data,
            String b64data,
            Long version,
            String epoch
    ) {
        this.channel = channel;
        this.key = key;
        this.data = data;
        this.b64data = b64data;
        this.version = version;
        this.epoch = epoch;
    }

    public SharedPollPublishRequest() {
    }

    public static SharedPollPublishRequestBuilder builder() {
        return new SharedPollPublishRequestBuilder();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SharedPollPublishRequest sharedPollPublishRequest = (SharedPollPublishRequest) o;
        return Objects.equals(this.channel, sharedPollPublishRequest.channel) &&
               Objects.equals(this.key, sharedPollPublishRequest.key) &&
               Objects.equals(this.data, sharedPollPublishRequest.data) &&
               Objects.equals(this.b64data, sharedPollPublishRequest.b64data) &&
               Objects.equals(this.version, sharedPollPublishRequest.version) &&
               Objects.equals(this.epoch, sharedPollPublishRequest.epoch);
    }

    @Override
    public int hashCode() {
        return Objects.hash(channel, key, data, b64data, version, epoch);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SharedPollPublishRequest {\n");

        sb.append("    channel: ").append(toIndentedString(channel)).append("\n");
        sb.append("    key: ").append(toIndentedString(key)).append("\n");
        sb.append("    data: ").append(toIndentedString(data)).append("\n");
        sb.append("    b64data: ").append(toIndentedString(b64data)).append("\n");
        sb.append("    version: ").append(toIndentedString(version)).append("\n");
        sb.append("    epoch: ").append(toIndentedString(epoch)).append("\n");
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

    public Long getVersion() {
        return this.version;
    }

    public String getEpoch() {
        return this.epoch;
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

    @JsonProperty("version")
    public void setVersion(Long version) {
        this.version = version;
    }

    @JsonProperty("epoch")
    public void setEpoch(String epoch) {
        this.epoch = epoch;
    }

    public static class SharedPollPublishRequestBuilder {
        private String channel;
        private String key;
        private Object data;
        private String b64data;
        private Long version;
        private String epoch;

        SharedPollPublishRequestBuilder() {
        }

        @JsonProperty("channel")
        public SharedPollPublishRequestBuilder channel(String channel) {
            this.channel = channel;
            return this;
        }

        @JsonProperty("key")
        public SharedPollPublishRequestBuilder key(String key) {
            this.key = key;
            return this;
        }

        @JsonProperty("data")
        public SharedPollPublishRequestBuilder data(Object data) {
            this.data = data;
            return this;
        }

        @JsonProperty("b64data")
        public SharedPollPublishRequestBuilder b64data(String b64data) {
            this.b64data = b64data;
            return this;
        }

        @JsonProperty("version")
        public SharedPollPublishRequestBuilder version(Long version) {
            this.version = version;
            return this;
        }

        @JsonProperty("epoch")
        public SharedPollPublishRequestBuilder epoch(String epoch) {
            this.epoch = epoch;
            return this;
        }

        public SharedPollPublishRequest build() {
            return new SharedPollPublishRequest(
                    this.channel,
                    this.key,
                    this.data,
                    this.b64data,
                    this.version,
                    this.epoch
            );
        }

        public String toString() {
            return "SharedPollPublishRequest.SharedPollPublishRequestBuilder(channel=" +
                   this.channel +
                   ", key=" +
                   this.key +
                   ", data=" +
                   this.data +
                   ", b64data=" +
                   this.b64data +
                   ", version=" +
                   this.version +
                   ", epoch=" +
                   this.epoch +
                   ")";
        }
    }
}
