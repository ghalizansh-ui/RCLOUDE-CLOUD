const express = require("express");
const cors = require("cors");
const { randomUUID } = require("crypto");

const app = express();
const PORT = 3000;

app.use(cors());
app.use(express.json());

const devices = [];

app.get("/", (req, res) => {
    res.json({
        app: "RCLOUDE",
        version: "1.0.0",
        message: "RCLOUDE Backend is running"
    });
});

app.get("/api/health", (req, res) => {
    res.json({
        status: "online",
        server: "RCLOUDE",
        androidCloud: "not_configured"
    });
});

app.get("/api/devices", (req, res) => {
    res.json({
        total: devices.length,
        devices
    });
});

app.post("/api/devices/create", (req, res) => {
    const device = {
        id: randomUUID(),
        name: "RCLOUDE Android 01",
        status: "stopped",
        type: "simulation",
        createdAt: new Date().toISOString()
    };

    devices.push(device);

    res.status(201).json({
        success: true,
        message: "Simulated device created",
        device
    });
});

app.post("/api/devices/:id/start", (req, res) => {
    const device = devices.find(d => d.id === req.params.id);

    if (!device) {
        return res.status(404).json({
            error: "Device not found"
        });
    }

    device.status = "running";

    res.json({
        success: true,
        message: "Simulation started",
        device
    });
});

app.post("/api/devices/:id/stop", (req, res) => {
    const device = devices.find(d => d.id === req.params.id);

    if (!device) {
        return res.status(404).json({
            error: "Device not found"
        });
    }

    device.status = "stopped";

    res.json({
        success: true,
        message: "Simulation stopped",
        device
    });
});

app.listen(PORT, "127.0.0.1", () => {
    console.log("================================");
    console.log("       RCLOUDE BACKEND");
    console.log("================================");
    console.log(`Server: http://127.0.0.1:${PORT}`);
    console.log("Status: RUNNING");
});
