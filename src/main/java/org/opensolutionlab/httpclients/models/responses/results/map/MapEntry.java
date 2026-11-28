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

package org.opensolutionlab.httpclients.models.responses.results.map;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

/**
 * Map entry
 */
public class MapEntry {

  /**
   * Key of the entry
   */
  @JsonProperty("key")
  private String key;

  /**
   * Custom JSON data stored by the key
   */
  @JsonProperty("data")
  private Object data;

  /**
   * Publication tags
   */
  @JsonProperty("tags")
  private Map<String, String> tags;

  /**
   * Stream offset of the entry
   */
  @JsonProperty("offset")
  private Long offset;

  /**
   * Score of the entry used for sorting
   */
  @JsonProperty("score")
  private Long score;

  /**
   * Whether the entry was removed
   */
  @JsonProperty("removed")
  private Boolean removed;

  /**
   * Time of the entry in milliseconds since epoch
   */
  @JsonProperty("time")
  private Long time;

  public MapEntry(String key, Object data, Map<String, String> tags, Long offset, Long score, Boolean removed, Long time) {
    this.key = key;
    this.data = data;
    this.tags = tags;
    this.offset = offset;
    this.score = score;
    this.removed = removed;
    this.time = time;
  }

  public MapEntry() {
  }

  public String getKey() {
    return this.key;
  }

  public Object getData() {
    return this.data;
  }

  public Map<String, String> getTags() {
    return this.tags;
  }

  public Long getOffset() {
    return this.offset;
  }

  public Long getScore() {
    return this.score;
  }

  public Boolean getRemoved() {
    return this.removed;
  }

  public Long getTime() {
    return this.time;
  }

  @JsonProperty("key")
  public void setKey(String key) {
    this.key = key;
  }

  @JsonProperty("data")
  public void setData(Object data) {
    this.data = data;
  }

  @JsonProperty("tags")
  public void setTags(Map<String, String> tags) {
    this.tags = tags;
  }

  @JsonProperty("offset")
  public void setOffset(Long offset) {
    this.offset = offset;
  }

  @JsonProperty("score")
  public void setScore(Long score) {
    this.score = score;
  }

  @JsonProperty("removed")
  public void setRemoved(Boolean removed) {
    this.removed = removed;
  }

  @JsonProperty("time")
  public void setTime(Long time) {
    this.time = time;
  }
}
