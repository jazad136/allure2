/*
 *  Copyright 2016-2026 Qameta Software Inc
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package io.qameta.allure.ga;

/**
 * @author charlie (Dmitry Baev).
 */
public class GaEvent {
    private String name;
    private Object params;

    public String getName() {
        return this.name;
    }

    public Object getParams() {
        return this.params;
    }

    /**
     * @return {@code this}.
     */
    public GaEvent setName(final String name) {
        this.name = name;
        return this;
    }

    /**
     * @return {@code this}.
     */
    public GaEvent setParams(final Object params) {
        this.params = params;
        return this;
    }

    @Override
    public String toString() {
        return "GaEvent(name=" + this.getName() + ", params=" + this.getParams() + ")";
    }
}
