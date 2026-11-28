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

/**
 * Map publish result
 */
public class MapPublishResult {

  /**
   * Offset of publication in map stream
   */
  @JsonProperty("offset")
  private Long offset;

  /**
   * Epoch of current map stream
   */
  @JsonProperty("epoch")
  private String epoch;

  /**
   * Whether the publication was suppressed
   */
  @JsonProperty("suppressed")
  private Boolean suppressed;

  /**
   * Reason of suppression
   */
  @JsonProperty("suppress_reason")
  private String suppressReason;

  public MapPublishResult(Long offset, String epoch, Boolean suppressed, String suppressReason) {
    this.offset = offset;
    this.epoch = epoch;
    this.suppressed = suppressed;
    this.suppressReason = suppressReason;
  }

  public MapPublishResult() {
  }

  public Long getOffset() {
    return this.offset;
  }

  public String getEpoch() {
    return this.epoch;
  }

  public Boolean getSuppressed() {
    return this.suppressed;
  }

  public String getSuppressReason() {
    return this.suppressReason;
  }

  @JsonProperty("offset")
  public void setOffset(Long offset) {
    this.offset = offset;
  }

  @JsonProperty("epoch")
  public void setEpoch(String epoch) {
    this.epoch = epoch;
  }

  @JsonProperty("suppressed")
  public void setSuppressed(Boolean suppressed) {
    this.suppressed = suppressed;
  }

  @JsonProperty("suppress_reason")
  public void setSuppressReason(String suppressReason) {
    this.suppressReason = suppressReason;
  }
}
