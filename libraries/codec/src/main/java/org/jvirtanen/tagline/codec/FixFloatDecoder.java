/*
 * Copyright 2024 Jussi Virtanen
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.jvirtanen.tagline.codec;

import static org.jvirtanen.tagline.codec.FixConstants.*;

class FixFloatDecoder {

    private static final int MAX_DIGITS = 19;

    static void decode(final byte[] bytes, int index, final int length, final FixFloat container) {
        int endIndex = index + length;

        boolean isNegative = length > 0 && bytes[index] == '-';
        if (isNegative)
            index++;

        if (index == endIndex)
            notFloat();

        int numDigits = endIndex - index;
        if (numDigits > MAX_DIGITS + 1)
            unrepresentableFloat();

        byte b = bytes[index++];
        if (b < '0' || b > '9')
            notFloat();

        long unscaledValue = b - '0';

        while (index < endIndex) {
            b = bytes[index++];
            if (b == '.')
                break;

            if (b < '0' || b > '9')
                notFloat();

            unscaledValue = 10 * unscaledValue + b - '0';
        }

        int scale = 0;

        if (b == '.') {
            if (index == endIndex)
                notFloat();

            numDigits--;
            scale = endIndex - index;
        }

        while (index < endIndex) {
            b = bytes[index++];
            if (b < '0' || b > '9')
                notFloat();

            unscaledValue = 10 * unscaledValue + b - '0';
        }

        if (numDigits > MAX_DIGITS)
            unrepresentableFloat();

        if (isNegative) {
            unscaledValue = -unscaledValue;
            if (unscaledValue > 0)
                unrepresentableFloat();
        } else if (unscaledValue < 0) {
            unrepresentableFloat();
        }

        container.setValue(unscaledValue, scale);
    }

    private static void notFloat() {
        throw new FixDecoderException("Not a Float");
    }

    private static void unrepresentableFloat() {
        throw new FixDecoderException("Unrepresentable Float");
    }

}
