/*
 *  Copyright 2026 Jonathan Saddler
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
package io.qameta.allure.entity;

import java.io.Serializable;
import static java.util.Objects.isNull;

/**
 * @author charlie (Dmitry Baev).
 */
public class Time implements Serializable {
    private static final long serialVersionUID = 1L;
    protected Long start;
    protected Long stop;
    protected Long duration;

    public static Time create(final Long duration) {
        return new Time().setDuration(duration);
    }

    public static Time create(final Long start, final Long stop) {
        return new Time().setStart(start).setStop(stop).setDuration(isNull(start) || isNull(stop) ? null : stop - start);
    }


    public Long getStart() {
        return this.start;
    }

    public Long getStop() {
        return this.stop;
    }

    public Long getDuration() {
        return this.duration;
    }

    /**
     * @return {@code this}.
     */
    public Time setStart(final Long start) {
        this.start = start;
        return this;
    }

    /**
     * @return {@code this}.
     */
    public Time setStop(final Long stop) {
        this.stop = stop;
        return this;
    }

    /**
     * @return {@code this}.
     */
    public Time setDuration(final Long duration) {
        this.duration = duration;
        return this;
    }
}
