# order-pizza-b2b-api
Mock B2B layer for [order-pizza-ui/](https://github.com/jnportales/order-pizza-ui/). This project is meant to illustrate two design decisions. One being that our Web UI should have it's own dedicated backend, not a vendor controlled backend. And Two that we should have a B2B layer that defines how communication flows between our systems and the vendor system. However keep in mind that since this is a POC demo illustrating Web UI interactions with a vendor both of these components (Internal API and B2B) are rolled into one layer. In a real world design these systems should be separated.

# Need for Internal API
* Our own internal systems should control our Web UI. If we connect our Web UI direct to the vendor then we are essentially handing over control of our Web UI to the vendor.
* Our internal systems should define and decide how and when to communicate with the vendor backend. Opening our vendor communications to client browsers is a security risk where bad-actors can contact the vendor backend on our behalf.
* Vendor communication through our internal systems also allows us to gather statistics, monitor activity and traffic, alert on issues or errors, and cache data.

# Need for B2B layer
* B2B would limit, monitor, and secure connections between our systems and the vendor.
* Also it would define the endpoints allowed through company firewalls

# Human Development Tools Used
This are notable tools, but not an inclusive list
* OS: Linux Mint
* IDE: Codium
* Language: Java JDK 25
* VCS and repository: Git and Github.com
  * [source repo: order-pizza-b2b-api](https://github.com/jnportales/order-pizza-b2b-api)
* CI/CD Platform: Gitlab.com
  * Container Registry: Gitlab.com
  * [CI/CD for order-pizza-b2b-api](https://gitlab.com/order-pizza-demo/order-pizza-b2b-api/-/pipelines)
* Java Runtime Environment: JRE 25
* Software Image Management and Container Orchestration: Docker; Docker Compose;
  * Containerized JRE 25

# Testing Tools
Because this project is to illustrated a design choice and no actual logic was needed there are no testing practices besides Integration Testing.
* Integration Testing
  * Postman

# AI Tools Used
* LLMs
  * local LLM served by ollama
    * gemma4:12b
  * gemini 3.5 Flash Lite
  * https://gemini.google.com/app
  * google search
* Opencode
  * Opencode was the sole AI coding agent used
    * gemma4:12b
    * gemini 3.5 Flash Lite

# Development Methodology
This project is primarily a passthrough or proxy, as it is again illustrative of design choice. AI was primarily used to generate the Java code, but it was done in an iterative style defining and developing single endpoints at a time. AI was used to refactor the client code into it's own class. I had to fix several mistakes that the AI had made as we iterated through the code creation, and also I modified some of the configurations to meet needs (example: adding a variable to define API client timeouts).

All other CI/CD and Docker/Compose configurations were written by me.

# Usage
Clone repository locally. This application is designed to run against a "vendor api" that runs locally in my own environment. In order to run the full ui and this B2B api on your local machine checkout the `config-for-localhost-vendor` branch. Then build and run the app with gradle.
```bash
git checkout config-for-localhost-vendor
./gradlew clean build app:run
```
Also clone and setup the faux vendor api from one of the following locations:
* https://github.com/ryan-jeffords-heb/order-pizza-api
* https://github.com/jnportales/order-pizza-api
  * this is configured for python3