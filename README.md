# 🚀 AlgoVisualEngine: High-Performance Algorithmic Monitor

**Frontend UI Repository:** [https://github.com/NitishMangalam/algo-visual-engine-frontend](https://github.com/NitishMangalam/algo-visual-engine-frontend)

---

A robust full-stack platform built with **Java 21**, **Spring Boot**, and **Angular 18**. This project visualizes core computer science algorithms while demonstrating industrial-grade system observability using **Docker**, **Prometheus**, and **Grafana**.

---

## 🛠 Features & Visual Proof

### 🔍 1. Trie Autocomplete (Real-time Search)
- Implements a Prefix Tree (Trie) for $O(L)$ search complexity.
- **Watch Demo:** [Trie Autocomplete](./media/trie_autocomplete.mp4)

### 🛣 2. Dijkstra’s Shortest Path Finder
- Graph-based routing algorithm to find the most efficient path between cities.
- **Watch Demo:** [Dijkstra Pathfinder](./media/dijkstra_pathfinder.mp4)

### 🎒 3. Knapsack Optimizer (Dynamic Programming)
- Solves the 0/1 Knapsack problem using optimal substructure and memoization.
- **Watch Demo:** [Knapsack Optimization](./media/knapsack_optimization.mp4)

---

## 📈 Observability & System Health
To ensure production readiness, the system is fully containerized. I integrated **Prometheus** to scrape metrics and **Grafana** for real-time health monitoring.

![System Heartbeat](./media/monitoring_health.png)
*Current Status: System Live and Healthy (Heartbeat: 1)*

---

## 🏗 Tech Stack
- **Backend:** Java 21, Spring Boot, Spring AOP (for execution tracking).
- **Frontend:** Angular 18, RxJS.
- **DevOps:** Docker, Docker Compose, Prometheus, Grafana.
- **Algorithms:** Trie, Dijkstra's (Graphs), Dynamic Programming.

---

## 🚀 How to Run
1. Clone the repository.
2. Run `docker-compose up -d` to start the monitoring services.
3. Run the Spring Boot application and Angular frontend.
