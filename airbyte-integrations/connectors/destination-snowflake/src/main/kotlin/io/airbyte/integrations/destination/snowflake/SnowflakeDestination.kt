/*
 * Copyright (c) 2026 Airbyte, Inc., all rights reserved.
 */
package io.airbyte.integrations.destination.snowflake

import io.airbyte.cdk.AirbyteDestinationRunner

fun main(args: Array<String>) {
    // JDBC 4.x still expects this literal selector, even though the implementation moved.
    System.setProperty("net.snowflake.jdbc.loggerImpl", "net.snowflake.client.log.SLF4JLogger")

    AirbyteDestinationRunner.run(*args)
}
