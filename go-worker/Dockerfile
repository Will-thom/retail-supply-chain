FROM golang:1.21-alpine
WORKDIR /app
COPY main.go .
RUN go build -o go-worker main.go
CMD ["./go-worker"]
