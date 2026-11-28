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
 * Map stats result
 */
public class MapStatsResult {

  /**
   * Number of keys in the map
   */
  @JsonProperty("num_keys")
  private Integer numKeys;

  public MapStatsResult(Integer numKeys) {
    this.numKeys = numKeys;
  }

  public MapStatsResult() {
  }

  public Integer getNumKeys() {
    return this.numKeys;
  }

  @JsonProperty("num_keys")
  public void setNumKeys(Integer numKeys) {
    this.numKeys = numKeys;
  }
}
