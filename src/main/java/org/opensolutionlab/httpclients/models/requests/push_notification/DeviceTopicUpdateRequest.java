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

package org.opensolutionlab.httpclients.models.requests.push_notification;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.opensolutionlab.httpclients.models.requests.RequestModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Device Topic Update Request
 */
public class DeviceTopicUpdateRequest implements RequestModel {

    /**
     * <b>Required.</b> Device ID
     */
    @JsonProperty("device_id")
    private String deviceId;

    /**
     * <b>Required.</b> add or remove or set
     */
    @JsonProperty("op")
    private String op;

    /**
     * List of topics
     */
    @JsonProperty("topics")
    private List<String> topics;

    /**
     * User filter for devices
     */
    @JsonProperty("user")
    private String user;

    public DeviceTopicUpdateRequest(String deviceId, String op, List<String> topics) {
        this.deviceId = deviceId;
        this.op = op;
        this.topics = topics;
    }

    public DeviceTopicUpdateRequest() {
    }

    public static DeviceTopicUpdateRequestBuilder builder() {
        return new DeviceTopicUpdateRequestBuilder();
    }

    public DeviceTopicUpdateRequest addTopicsItem(String topicsItem) {

        if (this.topics == null) {
            this.topics = new ArrayList<String>();
        }

        this.topics.add(topicsItem);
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
        DeviceTopicUpdateRequest deviceTopicUpdateRequest = (DeviceTopicUpdateRequest) o;
        return Objects.equals(this.deviceId, deviceTopicUpdateRequest.deviceId) &&
               Objects.equals(this.op, deviceTopicUpdateRequest.op) &&
               Objects.equals(this.topics, deviceTopicUpdateRequest.topics) &&
               Objects.equals(this.user, deviceTopicUpdateRequest.user);
    }

    @Override
    public int hashCode() {
        return Objects.hash(deviceId, op, topics, user);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class DeviceTopicUpdateRequest {\n");

        sb.append("    deviceId: ").append(toIndentedString(deviceId)).append("\n");
        sb.append("    op: ").append(toIndentedString(op)).append("\n");
        sb.append("    topics: ").append(toIndentedString(topics)).append("\n");
        sb.append("    user: ").append(toIndentedString(user)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getOp() {
        return this.op;
    }

    public List<String> getTopics() {
        return this.topics;
    }

    public String getUser() {
        return this.user;
    }

    @JsonProperty("device_id")
    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    @JsonProperty("op")
    public void setOp(String op) {
        this.op = op;
    }

    @JsonProperty("topics")
    public void setTopics(List<String> topics) {
        this.topics = topics;
    }

    @JsonProperty("user")
    public void setUser(String user) {
        this.user = user;
    }

    public static class DeviceTopicUpdateRequestBuilder {
        private String deviceId;
        private String op;
        private List<String> topics;
        private String user;

        DeviceTopicUpdateRequestBuilder() {
        }

        @JsonProperty("device_id")
        public DeviceTopicUpdateRequestBuilder deviceId(String deviceId) {
            this.deviceId = deviceId;
            return this;
        }

        @JsonProperty("op")
        public DeviceTopicUpdateRequestBuilder op(String op) {
            this.op = op;
            return this;
        }

        @JsonProperty("topics")
        public DeviceTopicUpdateRequestBuilder topics(List<String> topics) {
            this.topics = topics;
            return this;
        }

        @JsonProperty("user")
        public DeviceTopicUpdateRequestBuilder user(String user) {
            this.user = user;
            return this;
        }

        public DeviceTopicUpdateRequest build() {
            DeviceTopicUpdateRequest request = new DeviceTopicUpdateRequest(this.deviceId, this.op, this.topics);
            request.setUser(this.user);
            return request;
        }

        public String toString() {
            return "DeviceTopicUpdateRequest.DeviceTopicUpdateRequestBuilder(deviceId=" +
                   this.deviceId +
                   ", op=" +
                   this.op +
                   ", topics=" +
                   this.topics +
                   ", user=" +
                   this.user +
                   ")";
        }
    }
}
