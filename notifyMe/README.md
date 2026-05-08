# Models 
## travelTime.py
** collecting travel time and weather data into a single json file** 
1) api request to google to get the travel time 
```python
    url = "https://maps.googleapis.com/maps/api/distancematrix/json"
    params = {
        'origins': f"{origin[0]},{origin[1]}",  # Latitude, Longitude of Origin
        'destinations': f"{destination[0]},{destination[1]}",  # Latitude, Longitude of Destination
        'mode': mode,  # Travel mode: driving, walking, bicycling, or transit
        'key': api_key
    }
    response = requests.get(url,params)
```
2) get weather data: api.open-meteo.com/v1/forecast
3) write_var_to_json
    - time 
    - day of the week
    - current_time
    - current_temperature
    - start_latitude
    - start_longitude
    - end_latitude
    - end_longitude
    - travel_time

## non_linear_model.py
1) load dataset
2) convert data to numpy array 
3) split travel times into 12 bins -> balance dataset
    - travel time in the range of 10-15min overnumbered the other travel time data   
4) balacne data set  
5) extract features & target var 
6) split training & testing 
7) train random forest model (both balanced & unbalanced datasets) 

# Docker 
## Azure 
1) Azure Web App for the frontend image 
2) Azure Kubernetes Services for: 
    - main js backend server 
    - route_model 
    - non_linear_model
    - cnn_model

## Local 
1) Docker containers for:
    - main js backend server 
    - non_linear_model
    - route_model
2) npm start: react localhost frontend 

# BackEnd: node.js + fastapi
## requirement.txt: pip install 
    - fastapi: python web application framework 
    - uvicorn: pyhton server 
    - numpy: numerical computing library
        - array / math operations / linear algebra / scientific computing 
    - requests: making http requests ## server.js
    - scikit-learn & pandas: ML training 

## Server.js
### dependencies 
    - express: node.js web application framework 
    - cors(cross origin resource sharing): middleware which runs on a sever / security mechanism for access control 
    - axios: python webserver
    - portfinder: find available port
    - exec: exe commands 

### GetWeatherData
    - Weather_API: api.open-meteo.com/v1/forecast
    - collect current temp + precipitation

### getTime 
    - current_time + date + dat of the week 

### app.post ("/api/save-locations") 
1) collect weather data + time 
2) get prediction from a model fast api 
```js
const response = await axios.post(`http://model:${model_port}/predict`, { features });
const prediction = response.data.prediction;
```
3) get route from a route fast api 
```js
const routeResponse = await axios.post(`http://route:${route_port}/route`, routeFeature);
const route_points = routeResponse.data.route;
```
4) return back all the data back to frontend 

## fastapi_model.py
```python 
# load pre-built model saved in pkl format 
open Models/travel_time-balanced.pkl

# predict using a model
@app.post("/predict")
    prediction = model.predict(features).tolist()
```

## fastapi_route.py 
**request route data to tomtom
```python 
@app.post("/route")
url = f"https://api.tomtom.com/routing/1/calculateRoute/{start['lat']},{start['lng']}:{end['lat']},{end['lng']}/json?key={TOMTOM_API_KEY}&routeType=fastest&instructionsType=text&traffic=true&travelMode=car"

response = requests.get(url)
route_data = response.json()  
save_route_to_file(route_data)  
```


# FrontEnd: react-script
## package.json: node.js pacakge manager 
    - npm install for dependencies 
        - leaflet
        - python-shell
        - react-scripts
        - react-dom
        - react 

## index.js: main  
```js 
import App from "./App"

<React.StrictMode>
    <App />
</React.StrictMode>
```

## App.js
```js
<div>
    <Map />
<div> 
```

## Map.js
```js
import "./MapStyles.css";

1) Display map from openstreetmap.org
2) Display route on map using leafletMap
3) Location search engine using graphhopper + suggestion list 
4) Send departure & destination data to backend 
5) Display the results 

```
