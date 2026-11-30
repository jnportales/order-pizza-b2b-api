# order-pizza-b2b-api
Mock B2B layer for [order-pizza-ui/](https://github.com/jnportales/order-pizza-ui/). This project is meant to illustrate two design decisions. One being that our Web UI should have it's own dedicated backend, not a vendor controlled backend. And Two that we should have a B2B layer that defines how communication flows between our systems and the vendor system. However keep in mind that since this is a POC demo illustrating Web UI interactions with a vendor both of these components (Internal API and B2B) are rolled into one layer. In a real world design these systems should be separated.

# Need for Internal API
* Our own internal systems should control our Web UI. If we connect our Web UI direct to the vendor then we are essentially handing over control of our Web UI to the vendor.
* Our internal systems should define and decide how and when to communicate with the vendor backend. Opening our vendor communications to client browsers is a security risk where bad-actors can contact the vendor backend on our behalf.
* Vendor communication through our internal systems also allows us to gather statistics, monitor activity and traffic, alert on issues or errors, and cache data.

# Need for B2B layer
* B2B would limit, monitor, and secure connections between our systems and the vendor.
* Also it would define the endpoints allowed through company firewalls