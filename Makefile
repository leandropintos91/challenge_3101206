IMAGE_NAME=myapp
CONTAINER_NAME=myapp-container
PORT=8080

build:
	docker build -t $(IMAGE_NAME) .

run: build
	docker run --rm -p $(PORT):8080 --name $(CONTAINER_NAME) $(IMAGE_NAME)

stop:
	docker stop $(CONTAINER_NAME) || true

clean:
	docker rmi $(IMAGE_NAME) || true
