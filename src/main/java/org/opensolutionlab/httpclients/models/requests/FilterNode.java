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

package org.opensolutionlab.httpclients.models.requests;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Objects;

/**
 * Filter Node
 */
public class FilterNode {

    /**
     * Logical operator combining nested nodes: "and" or "or"
     */
    @JsonProperty("op")
    private String op;

    /**
     * Key to compare (may be used instead of the top-level filter key)
     */
    @JsonProperty("key")
    private String key;

    /**
     * Comparison operator: "eq" or "in"
     */
    @JsonProperty("cmp")
    private String cmp;

    /**
     * Value to compare against for "eq"
     */
    @JsonProperty("val")
    private String val;

    /**
     * Values to compare against for "in"
     */
    @JsonProperty("vals")
    private List<String> vals;

    /**
     * Nested filter nodes combined by the operator
     */
    @JsonProperty("nodes")
    private List<FilterNode> nodes;

    public FilterNode(
            String op,
            String key,
            String cmp,
            String val,
            List<String> vals,
            List<FilterNode> nodes
    ) {
        this.op = op;
        this.key = key;
        this.cmp = cmp;
        this.val = val;
        this.vals = vals;
        this.nodes = nodes;
    }

    public FilterNode() {
    }

    public static FilterNodeBuilder builder() {
        return new FilterNodeBuilder();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        FilterNode filterNode = (FilterNode) o;
        return Objects.equals(this.op, filterNode.op) &&
               Objects.equals(this.key, filterNode.key) &&
               Objects.equals(this.cmp, filterNode.cmp) &&
               Objects.equals(this.val, filterNode.val) &&
               Objects.equals(this.vals, filterNode.vals) &&
               Objects.equals(this.nodes, filterNode.nodes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(op, key, cmp, val, vals, nodes);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class FilterNode {\n");

        sb.append("    op: ").append(toIndentedString(op)).append("\n");
        sb.append("    key: ").append(toIndentedString(key)).append("\n");
        sb.append("    cmp: ").append(toIndentedString(cmp)).append("\n");
        sb.append("    val: ").append(toIndentedString(val)).append("\n");
        sb.append("    vals: ").append(toIndentedString(vals)).append("\n");
        sb.append("    nodes: ").append(toIndentedString(nodes)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }

    public String getOp() {
        return this.op;
    }

    public String getKey() {
        return this.key;
    }

    public String getCmp() {
        return this.cmp;
    }

    public String getVal() {
        return this.val;
    }

    public List<String> getVals() {
        return this.vals;
    }

    public List<FilterNode> getNodes() {
        return this.nodes;
    }

    @JsonProperty("op")
    public void setOp(String op) {
        this.op = op;
    }

    @JsonProperty("key")
    public void setKey(String key) {
        this.key = key;
    }

    @JsonProperty("cmp")
    public void setCmp(String cmp) {
        this.cmp = cmp;
    }

    @JsonProperty("val")
    public void setVal(String val) {
        this.val = val;
    }

    @JsonProperty("vals")
    public void setVals(List<String> vals) {
        this.vals = vals;
    }

    @JsonProperty("nodes")
    public void setNodes(List<FilterNode> nodes) {
        this.nodes = nodes;
    }

    public static class FilterNodeBuilder {
        private String op;
        private String key;
        private String cmp;
        private String val;
        private List<String> vals;
        private List<FilterNode> nodes;

        FilterNodeBuilder() {
        }

        @JsonProperty("op")
        public FilterNodeBuilder op(String op) {
            this.op = op;
            return this;
        }

        @JsonProperty("key")
        public FilterNodeBuilder key(String key) {
            this.key = key;
            return this;
        }

        @JsonProperty("cmp")
        public FilterNodeBuilder cmp(String cmp) {
            this.cmp = cmp;
            return this;
        }

        @JsonProperty("val")
        public FilterNodeBuilder val(String val) {
            this.val = val;
            return this;
        }

        @JsonProperty("vals")
        public FilterNodeBuilder vals(List<String> vals) {
            this.vals = vals;
            return this;
        }

        @JsonProperty("nodes")
        public FilterNodeBuilder nodes(List<FilterNode> nodes) {
            this.nodes = nodes;
            return this;
        }

        public FilterNode build() {
            return new FilterNode(this.op, this.key, this.cmp, this.val, this.vals, this.nodes);
        }

        public String toString() {
            return "FilterNode.FilterNodeBuilder(op=" +
                   this.op +
                   ", key=" +
                   this.key +
                   ", cmp=" +
                   this.cmp +
                   ", val=" +
                   this.val +
                   ", vals=" +
                   this.vals +
                   ", nodes=" +
                   this.nodes +
                   ")";
        }
    }
}
