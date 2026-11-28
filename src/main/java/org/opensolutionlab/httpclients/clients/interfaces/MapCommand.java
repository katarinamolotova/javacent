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

package org.opensolutionlab.httpclients.clients.interfaces;

import org.opensolutionlab.httpclients.exceptions.CentrifugoException;
import org.opensolutionlab.httpclients.models.requests.map.MapClearRequest;
import org.opensolutionlab.httpclients.models.requests.map.MapPublishRequest;
import org.opensolutionlab.httpclients.models.requests.map.MapReadStateRequest;
import org.opensolutionlab.httpclients.models.requests.map.MapReadStreamRequest;
import org.opensolutionlab.httpclients.models.requests.map.MapRemoveRequest;
import org.opensolutionlab.httpclients.models.requests.map.MapStatsRequest;
import org.opensolutionlab.httpclients.models.responses.results.map.MapPublishResult;
import org.opensolutionlab.httpclients.models.responses.results.map.MapReadStateResult;
import org.opensolutionlab.httpclients.models.responses.results.map.MapReadStreamResult;
import org.opensolutionlab.httpclients.models.responses.results.map.MapRemoveResult;
import org.opensolutionlab.httpclients.models.responses.results.map.MapStatsResult;

public interface MapCommand {

    /**
     * Publish data into a map channel
     *
     * @param request map publish request {@link MapPublishRequest}
     * @return map publish result {@link MapPublishResult}
     * @throws CentrifugoException base Centrifugo exception
     */
    MapPublishResult mapPublish(final MapPublishRequest request);

    /**
     * Publish a simple data into a map channel
     *
     * @param channel name of channel
     * @param key     key of the entry
     * @param data    data to publish
     * @return map publish result {@link MapPublishResult}
     * @throws CentrifugoException base Centrifugo exception
     */
    MapPublishResult mapPublish(final String channel, final String key, final Object data);

    /**
     * Remove an entry from a map channel
     *
     * @param request map remove request {@link MapRemoveRequest}
     * @return map remove result {@link MapRemoveResult}
     * @throws CentrifugoException base Centrifugo exception
     */
    MapRemoveResult mapRemove(final MapRemoveRequest request);

    /**
     * Read the current state of a map channel
     *
     * @param request map read state request {@link MapReadStateRequest}
     * @return map read state result {@link MapReadStateResult}
     * @throws CentrifugoException base Centrifugo exception
     */
    MapReadStateResult mapReadState(final MapReadStateRequest request);

    /**
     * Read the stream of changes of a map channel
     *
     * @param request map read stream request {@link MapReadStreamRequest}
     * @return map read stream result {@link MapReadStreamResult}
     * @throws CentrifugoException base Centrifugo exception
     */
    MapReadStreamResult mapReadStream(final MapReadStreamRequest request);

    /**
     * Get statistics of a map channel
     *
     * @param request map stats request {@link MapStatsRequest}
     * @return map stats result {@link MapStatsResult}
     * @throws CentrifugoException base Centrifugo exception
     */
    MapStatsResult mapStats(final MapStatsRequest request);

    /**
     * Get statistics of a map channel
     *
     * @param channel name of channel
     * @return map stats result {@link MapStatsResult}
     * @throws CentrifugoException base Centrifugo exception
     */
    MapStatsResult mapStats(final String channel);

    /**
     * Clear all entries of a map channel
     *
     * @param request map clear request {@link MapClearRequest}
     * @throws CentrifugoException base Centrifugo exception
     */
    void mapClear(final MapClearRequest request);

    /**
     * Clear all entries of a map channel
     *
     * @param channel name of channel
     * @throws CentrifugoException base Centrifugo exception
     */
    void mapClear(final String channel);
}
