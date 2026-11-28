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

package org.opensolutionlab.httpclients.models.requests.stats;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.opensolutionlab.httpclients.models.requests.FilterNode;
import org.opensolutionlab.httpclients.models.requests.RequestModel;

import java.util.Objects;

/**
 * Connections Request
 */
public class ConnectionsRequest implements RequestModel {

    /**
     * Fast filter by User ID
     */
    @JsonProperty("user")
    private String user;

    /**
     * CEL expression to filter users
     */
    @JsonProperty("expression")
    private String expression;

    /**
     * Filter by connection labels
     */
    @JsonProperty("label_filter")
    private FilterNode labelFilter;

    public ConnectionsRequest(String user, String expression) {
        this.user = user;
        this.expression = expression;
    }

    public ConnectionsRequest() {
    }

    public static ConnectionsRequestBuilder builder() {
        return new ConnectionsRequestBuilder();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ConnectionsRequest connectionsRequest = (ConnectionsRequest) o;
        return Objects.equals(this.user, connectionsRequest.user) &&
               Objects.equals(this.expression, connectionsRequest.expression) &&
               Objects.equals(this.labelFilter, connectionsRequest.labelFilter);
    }

    @Override
    public int hashCode() {
        return Objects.hash(user, expression, labelFilter);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ConnectionsRequest {\n");

        sb.append("    user: ").append(toIndentedString(user)).append("\n");
        sb.append("    expression: ").append(toIndentedString(expression)).append("\n");
        sb.append("    labelFilter: ").append(toIndentedString(labelFilter)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }

    public String getUser() {
        return this.user;
    }

    public String getExpression() {
        return this.expression;
    }

    public FilterNode getLabelFilter() {
        return this.labelFilter;
    }

    @JsonProperty("user")
    public void setUser(String user) {
        this.user = user;
    }

    @JsonProperty("expression")
    public void setExpression(String expression) {
        this.expression = expression;
    }

    @JsonProperty("label_filter")
    public void setLabelFilter(FilterNode labelFilter) {
        this.labelFilter = labelFilter;
    }

    public static class ConnectionsRequestBuilder {
        private String user;
        private String expression;
        private FilterNode labelFilter;

        ConnectionsRequestBuilder() {
        }

        @JsonProperty("user")
        public ConnectionsRequestBuilder user(String user) {
            this.user = user;
            return this;
        }

        @JsonProperty("expression")
        public ConnectionsRequestBuilder expression(String expression) {
            this.expression = expression;
            return this;
        }

        @JsonProperty("label_filter")
        public ConnectionsRequestBuilder labelFilter(FilterNode labelFilter) {
            this.labelFilter = labelFilter;
            return this;
        }

        public ConnectionsRequest build() {
            ConnectionsRequest connectionsRequest = new ConnectionsRequest(this.user, this.expression);
            connectionsRequest.setLabelFilter(this.labelFilter);
            return connectionsRequest;
        }

        public String toString() {
            return "ConnectionsRequest.ConnectionsRequestBuilder(user=" +
                   this.user +
                   ", expression=" +
                   this.expression +
                   ", labelFilter=" +
                   this.labelFilter +
                   ")";
        }
    }
}
