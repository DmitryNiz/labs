package org.example.managers;

import com.influxdb.v3.client.InfluxDBClient;
import com.influxdb.v3.client.Point;
import com.influxdb.v3.client.write.WriteOptions;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class InfluxDBManager {
    private final ScheduledExecutorService scheduler;
    private final CommandManager commandManager;
    private final String host = "https://us-east-1-1.aws.cloud2.influxdata.com:443";
    private final char[] token = System.getenv("INFLUXDB_TOKEN").toCharArray();
    private final String database = "Metrics";

    public InfluxDBManager(CommandManager commandManager){
        this.scheduler = Executors.newSingleThreadScheduledExecutor();
        this.commandManager = commandManager;
    }

    public void writeiInDB() {
        scheduler.scheduleAtFixedRate(() -> {
            try (InfluxDBClient client = InfluxDBClient.getInstance(host, token, null)) {
                List<Point> points = new ArrayList<>();
                commandManager.getCommands().forEach((key, element) -> {
                    points.add( Point.measurement("Metrics")
                            .setTag("Command", element.getName())
                            .setField("success", element.getMetricsManager().getSuccessCount())
                            .setField("failure", element.getMetricsManager().getFailureCount())
                            .setField("avgTime", element.getMetricsManager().getAverageTime())
                            .setTimestamp(Instant.now()));
                });
                if (!points.isEmpty()) {
                    client.writePoints(points, new WriteOptions.Builder().database(database).build());
                }
            } catch (Exception e) {
                System.err.println("Failed to write data");
                e.printStackTrace();
            }
        }, 0, 80, TimeUnit.SECONDS);
    }

    public void stopFlushing() {
        scheduler.shutdown();
        try {
            if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) {
                scheduler.shutdownNow();
            }
        } catch (InterruptedException e) {
            scheduler.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    public void queryData() {
        String sql = "";
        try (InfluxDBClient client = InfluxDBClient.getInstance(host, token, null)) {

        } catch (Exception e) {
            System.err.println("Failed to query data");
            e.printStackTrace();
        }
    }
}