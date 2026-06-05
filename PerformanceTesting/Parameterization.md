Parameterisation
We can pass parameters to the Request using Parameterization
JMeter internal parameters
Read Parameter values from CSV/Excel

Demo URL: https://openweathermap.org/current
API KEY: bd7f413abdadde68a8a41b65398d57b7

Current weather data for one location
By city name : You can call by city name or city name and country code. API responds with a list of results that match a searching
word.

Example of API call:
api.openweathermap.org/data/2.5/weather?q=${city},${country}&APPID=${APIKEY}

By city ID : You can call by city ID. API responds with exact result.

Example of API call:
api.openweathermap.org/data/2.5/weather?id=${id}&APPID=${APIKEY}

Parameters:
APPID {APIKEY} is your unique API key