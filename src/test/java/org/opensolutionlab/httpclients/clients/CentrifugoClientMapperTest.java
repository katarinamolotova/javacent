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

package org.opensolutionlab.httpclients.clients;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.opensolutionlab.httpclients.models.responses.PublishResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CentrifugoClientMapperTest {

    @Test
    void unknownFieldsDeserializationTest() throws Exception {
        final ObjectMapper mapper = CentrifugoClient.createObjectMapper();
        final PublishResponse response = mapper.readValue(
                "{\"result\":{\"offset\":1,\"epoch\":\"e\",\"future_field\":true}}",
                PublishResponse.class
        );

        assertEquals(1, response.getResult().getOffset().intValue());
        assertEquals("e", response.getResult().getEpoch());
    }
}
