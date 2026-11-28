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

import java.util.Map;
import java.util.Objects;

/**
 * Web Push Notification
 */
public class WebPushPushNotification {

    /**
     * Web Push headers
     */
    @JsonProperty("headers")
    private Map<String, String> headers;

    /**
     * Web Push payload
     */
    @JsonProperty("payload")
    private Object payload;

    public WebPushPushNotification(Map<String, String> headers, Object payload) {
        this.headers = headers;
        this.payload = payload;
    }

    public WebPushPushNotification() {
    }

    public static WebPushPushNotificationBuilder builder() {
        return new WebPushPushNotificationBuilder();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        WebPushPushNotification webPushPushNotification = (WebPushPushNotification) o;
        return Objects.equals(this.headers, webPushPushNotification.headers) &&
               Objects.equals(this.payload, webPushPushNotification.payload);
    }

    @Override
    public int hashCode() {
        return Objects.hash(headers, payload);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class WebPushPushNotification {\n");

        sb.append("    headers: ").append(toIndentedString(headers)).append("\n");
        sb.append("    payload: ").append(toIndentedString(payload)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public Object getPayload() {
        return this.payload;
    }

    @JsonProperty("headers")
    public void setHeaders(Map<String, String> headers) {
        this.headers = headers;
    }

    @JsonProperty("payload")
    public void setPayload(Object payload) {
        this.payload = payload;
    }

    public static class WebPushPushNotificationBuilder {
        private Map<String, String> headers;
        private Object payload;

        WebPushPushNotificationBuilder() {
        }

        @JsonProperty("headers")
        public WebPushPushNotificationBuilder headers(Map<String, String> headers) {
            this.headers = headers;
            return this;
        }

        @JsonProperty("payload")
        public WebPushPushNotificationBuilder payload(Object payload) {
            this.payload = payload;
            return this;
        }

        public WebPushPushNotification build() {
            return new WebPushPushNotification(this.headers, this.payload);
        }

        public String toString() {
            return "WebPushPushNotification.WebPushPushNotificationBuilder(headers=" +
                   this.headers +
                   ", payload=" +
                   this.payload +
                   ")";
        }
    }
}
