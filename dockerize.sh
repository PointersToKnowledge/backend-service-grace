#!/bin/bash 

if [ -z "$VERSION" ]; then 
    VERSION='latest'
fi

docker build --no-cache -t lanphgphm/service-grace:"$VERSION" .

docker push lanphgphm/service-grace:"$VERSION"