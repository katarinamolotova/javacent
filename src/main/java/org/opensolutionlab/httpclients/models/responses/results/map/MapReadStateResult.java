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

import java.util.List;

/**
 * Map read state result
 */
public class MapReadStateResult {

  /**
   * List of map entries
   */
  @JsonProperty("entries")
  private List<MapEntry> entries;

  /**
   * Offset of the map stream
   */
  @JsonProperty("offset")
  private Long offset;

  /**
   * Epoch of current map stream
   */
  @JsonProperty("epoch")
  private String epoch;

  /**
   * Cursor string for retrieving the next page, if not set - then no next page exists
   */
  @JsonProperty("cursor")
  private String cursor;

  public MapReadStateResult(List<MapEntry> entries, Long offset, String epoch, String cursor) {
    this.entries = entries;
    this.offset = offset;
    this.epoch = epoch;
    this.cursor = cursor;
  }

  public MapReadStateResult() {
  }

  public List<MapEntry> getEntries() {
    return this.entries;
  }

  public Long getOffset() {
    return this.offset;
  }

  public String getEpoch() {
    return this.epoch;
  }

  public String getCursor() {
    return this.cursor;
  }

  @JsonProperty("entries")
  public void setEntries(List<MapEntry> entries) {
    this.entries = entries;
  }

  @JsonProperty("offset")
  public void setOffset(Long offset) {
    this.offset = offset;
  }

  @JsonProperty("epoch")
  public void setEpoch(String epoch) {
    this.epoch = epoch;
  }

  @JsonProperty("cursor")
  public void setCursor(String cursor) {
    this.cursor = cursor;
  }
}
