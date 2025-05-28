# Robot World - Multi-Player Robot Combat Simulation

A sophisticated Java-based client-server application that simulates a virtual world where multiple robots can navigate, interact, and engage in combat. Built with modern Java technologies and following object-oriented design principles.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Architecture](#architecture)
- [Authors](#authors)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Building the Project](#building-the-project)
- [Running the Application](#running-the-application)
- [Testing](#testing)
- [Configuration](#configuration)
- [API Documentation](#api-documentation)
- [Troubleshooting](#troubleshooting)
- [Contributing](#contributing)
- [License](#license)


## 🌟 Overview

Robot World is a multi-threaded client-server application where players can launch different types of robots into a shared virtual world. Robots can move, look around, fire weapons, and interact with obstacles and other robots. The system supports real-time multiplayer gameplay with JSON-based communication protocol.

### Key Highlights

- **Multi-threaded Server**: Supports multiple concurrent client connections
- **Three Robot Types**: SNIPER, TANK, and SCOUT with unique capabilities
- **Real-time Combat**: Robots can fire weapons and engage in combat
- **Obstacle System**: Navigate around mountains, lakes, and bottomless pits
- **JSON Protocol**: Clean communication between client and server
- **Configurable World**: Customizable world size and obstacles via JSON configuration


## ✨ Features

### Robot Types

- **SNIPER**: Long-range (5), few shots (1), low shield (3), high vision (8)
- **TANK**: Short-range (2), many shots (5), high shield (8), low vision (5)
- **SCOUT**: Balanced stats with high vision (12)


### Commands

- **Movement**: `forward`, `back`, `turn left/right`
- **Combat**: `fire`, `reload`, `repair`
- **Information**: `look`, `state`
- **World**: `robots`, `dump` (server-side)


### World Features

- Configurable world dimensions
- Multiple obstacle types (MOUNTAIN, LAKE, BOTTOMLESS_PIT)
- Real-time robot tracking and collision detection
- Automatic cleanup of destroyed robots


## 🏗️ Architecture

```plaintext
┌─────────────────┐    JSON/TCP    ┌─────────────────┐
│     Client      │◄──────────────►│     Server      │
│                 │                │                 │
│ - User Interface│                │ - World Manager │
│ - Command Parser│                │ - Robot Manager │
│ - JSON Protocol │                │ - Multi-threaded│
└─────────────────┘                └─────────────────┘
                                           │
                                           ▼
                                   ┌─────────────────┐
                                   │   World Model   │
                                   │                 │
                                   │ - Robots        │
                                   │ - Obstacles     │
                                   │ - Combat System │
                                   └─────────────────┘
```

### Core Components

- **Server Package**: Multi-threaded server handling client connections
- **Client Package**: User interface and server communication
- **World Package**: Game world simulation and physics
- **Commands Package**: Command pattern implementation for all actions
- **Protocol Package**: JSON-based communication protocol
- **Robots Package**: Robot entities and type system


## 👥 Authors

This project was developed by a team of talented software engineering students:

| Name | Email | Role
|-----|-----|-----
| **Esihle Mkhusane** | [esmkhuscpt024@student.wethinkcode.co.za](mailto:esmkhuscpt024@student.wethinkcode.co.za) | Lead Developer / DevOps 
| **Jemima Kaluba** | [jekalubcpt024@student.wethinkcode.co.za](mailto:jekalubcpt024@student.wethinkcode.co.za) | Backend Developer / QA Engineer 
| **Thapelo Matabane** | [thmatabcpt024@student.wethinkcode.co.za](mailto:thmatabcpt024@student.wethinkcode.co.za) | Backend Developer / Integration Engineer
| **Qonda Mampofu** | [qomampocpt024@student.wethinkcode.co.za](mailto:qomampocpt024@student.wethinkcode.co.za) | Backend / Integration Engineer


*WeThinkCode_ Software Engineering Students - 2024*

## 🔧 Prerequisites

- **Java 17** or higher
- **Apache Maven 3.8+**
- **Git** (for cloning the repository)
- **Terminal/Command Prompt** access


### Verify Prerequisites

```shellscript
# Check Java version
java -version

# Check Maven version
mvn -version

# Check Git version
git --version
```

## 📦 Installation

1. **Clone the Repository**

```shellscript
git clone <repository-url>
cd oopextoyrobotgroup
```


2. **Verify Project Structure**

```shellscript
ls -la
# Should show: pom.xml, src/, target/, README.md, etc.
```




## 🔨 Building the Project

### Clean and Compile

```shellscript
# Clean previous builds and compile
mvn clean compile

# Compile with verbose output
mvn clean compile -X
```

### Package the Application

```shellscript
# Create JAR file
mvn clean package

# Skip tests during packaging
mvn clean package -DskipTests
```

### Verify Build

```shellscript
# Check target directory
ls target/
# Should show: robot-world-0.0.2.jar and classes/
```

## 🚀 Running the Application

### Method 1: Using Maven (Recommended)

**Terminal 1 - Start Server:**

```shellscript
mvn clean compile exec:java@run-server
```

**Terminal 2 - Start Client:**

```shellscript
mvn exec:java@run-client
```

### Method 2: Using Java Directly

**Terminal 1 - Start Server:**

```shellscript
mvn clean compile
java -cp target/classes za.co.wethinkcode.robots.server.Server
```

**Terminal 2 - Start Client:**

```shellscript
java -cp target/classes za.co.wethinkcode.robots.client.Client
```

### Method 3: Using JAR File

```shellscript
# Build JAR first
mvn clean package

# Run server
java -cp target/robot-world-0.0.2.jar za.co.wethinkcode.robots.server.Server

# Run client (in new terminal)
java -cp target/robot-world-0.0.2.jar za.co.wethinkcode.robots.client.Client
```

### Expected Output

**Server Output:**

```plaintext
Configuration loaded from world.json
World initialized:
  Size: 20x20
  Reload time: 5s
  Repair time: 3s
  Max shield: 5
  Obstacles loaded: 3
Server running & waiting for client connections.
Welcome to Robot World
```

**Client Output:**

```plaintext
Server: {"result":"OK","data":{"message":"Welcome to Robot World!"}}
Available commands:
  launch NAME TYPE - Launch a robot with name and type
  look - See what's around your robot
  ...
```

## 🧪 Testing

### Run All Tests

```shellscript
# Run unit tests
mvn test

# Run tests with coverage report
mvn clean test jacoco:report

# Run integration tests
mvn verify
```

### Run Specific Test Classes

```shellscript
# Run specific test class
mvn test -Dtest=WorldTest

# Run tests matching pattern
mvn test -Dtest="*CommandTest"

# Run tests with verbose output
mvn test -Dtest=RobotTest -X
```

### Test Coverage

```shellscript
# Generate coverage report
mvn clean test jacoco:report

# View coverage report
open target/site/jacoco/index.html
```

### Test Categories

- **Unit Tests**: Individual component testing
- **Integration Tests**: Component interaction testing
- **Command Tests**: All robot commands
- **Protocol Tests**: JSON communication
- **World Tests**: Game world simulation


## ⚙️ Configuration

### World Configuration (`src/main/resources/world.json`)

```json
{
  "world": {
    "width": 20,
    "height": 20
  },
  "robot": {
    "visibility": 10,
    "reloadTime": 5,
    "repairTime": 3,
    "maxShieldStrength": 5,
    "maxShots": 5
  },
  "obstacles": [
    {
      "type": "MOUNTAIN",
      "topLeft": {"x": -5, "y": 5},
      "bottomRight": {"x": -3, "y": 3}
    }
  ]
}
```

### Server Configuration

- **Port**: 5000 (configurable in `SimpleServer.PORT`)
- **Max Connections**: Unlimited (limited by system resources)
- **Protocol**: TCP with JSON messages


### JUnit Configuration (`src/test/resources/junit-platform.properties`)

```plaintext
junit.jupiter.execution.parallel.enabled=true
junit.jupiter.execution.parallel.mode.default=concurrent
junit.jupiter.extensions.autodetection.enabled=false
```

## 📚 API Documentation

### Client Commands

| Command | Syntax | Description
|-----|-----|-----
| `launch` | `launch <name> <type>` | Launch a robot (SNIPER/TANK/SCOUT)
| `forward` | `forward <steps>` | Move forward by steps
| `back` | `back <steps>` | Move backward by steps
| `turn` | `turn left/right` | Turn robot
| `look` | `look` | See surrounding objects
| `fire` | `fire` | Fire weapon
| `reload` | `reload` | Reload weapon
| `repair` | `repair` | Repair shields
| `state` | `state` | Get robot status
| `quit` | `quit` | Disconnect from server


### Server Commands

| Command | Description
|-----|-----|-----
| `robots` | List all robots in world
| `dump` | Show complete world state
| `quit` | Shutdown server


### JSON Protocol Examples

**Request:**

```json
{
  "robot": "MyRobot",
  "command": "launch",
  "arguments": ["SCOUT"]
}
```

**Response:**

```json
{
  "result": "OK",
  "data": {
    "message": "Ready",
    "position": [0, 0],
    "visibility": 12
  },
  "state": {
    "position": [0, 0],
    "direction": "NORTH",
    "shields": 5,
    "shots": 3,
    "status": "NORMAL"
  }
}
```

## 🔧 Troubleshooting

### Common Issues

**1. Connection Refused**

```shellscript
# Check if server is running
netstat -an | grep :5000

# Restart server
mvn exec:java@run-server
```

**2. Compilation Errors**

```shellscript
# Clean and rebuild
mvn clean compile

# Check Java version
java -version  # Should be 17+
```

**3. Test Failures**

```shellscript
# Run specific failing test
mvn test -Dtest=FailingTest

# Skip tests temporarily
mvn compile -DskipTests
```

**4. Port Already in Use**

```shellscript
# Find process using port 5000
netstat -ano | findstr :5000

# Kill process (Windows)
taskkill /PID <process_id> /F

# Kill process (Linux/Mac)
kill -9 <process_id>
```

### Performance Tips

- Use separate terminals for server and client
- Ensure adequate memory: `export MAVEN_OPTS="-Xmx1024m"`
- For multiple clients, increase server thread pool
- Monitor with: `jconsole` or `jvisualvm`


### Debug Mode

```shellscript
# Run with debug output
mvn exec:java@run-server -X

# Enable Java debugging
java -agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=5005 \
     -cp target/classes za.co.wethinkcode.robots.server.Server
```

## 🤝 Contributing

1. **Fork the Repository**
2. **Create Feature Branch**: `git checkout -b feature/amazing-feature`
3. **Commit Changes**: `git commit -m 'Add amazing feature'`
4. **Push to Branch**: `git push origin feature/amazing-feature`
5. **Open Pull Request**


### Development Guidelines

- Follow Java naming conventions
- Write comprehensive tests
- Update documentation
- Use meaningful commit messages
- Ensure all tests pass before submitting


### Code Style

- **Indentation**: 4 spaces
- **Line Length**: 120 characters
- **Naming**: camelCase for methods, PascalCase for classes
- **Comments**: Javadoc for public methods


## 📄 License

This project is developed as part of the WeThinkCode_ curriculum. All rights reserved to the authors and WeThinkCode_.

---

## 🎮 Quick Start Guide

1. **Clone and Build**:

```shellscript
git clone <repo-url>
cd oopextoyrobotgroup
mvn clean compile
```


2. **Start Server** (Terminal 1):

```shellscript
mvn exec:java@run-server
```


3. **Start Client** (Terminal 2):

```shellscript
mvn exec:java@run-client
```


4. **Launch Robot**:

```plaintext
> launch MyRobot SCOUT
```


5. **Start Playing**:

```plaintext
> look
> forward 5
> fire
```




**Happy Robot Battling! 🤖⚔️**

