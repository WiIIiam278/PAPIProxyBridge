/*
 * This file is part of PAPIProxyBridge, licensed under the Apache License 2.0.
 *
 *  Copyright (c) William278 <will27528@gmail.com>
 *  Copyright (c) contributors
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */

package net.william278.papiproxybridge.payload;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.Identifier;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;

@Getter
@RequiredArgsConstructor
public abstract class TemplatePayload {

    protected final byte[] bytes;

    public static byte[] getWrittenBytes(PacketByteBuf buf) {
        return buf.getWrittenBytes();
    }

    protected static void writeBytes(PacketByteBuf buf, byte[] v) {
        // The byte[] overload returns a netty ByteBuf, which shading relocates away from Minecraft's own netty
        try {
            buf.writeBytes(new ByteArrayInputStream(v), v.length);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public PacketByteBuf getPacketByteBuf() {
        PacketByteBuf buf = PacketByteBufs.create();
        buf.writeIdentifier(getId());
        writeBytes(buf, bytes);
        return buf;
    }

    abstract Identifier getId();
}