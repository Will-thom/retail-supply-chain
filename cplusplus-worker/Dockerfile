FROM gcc:12
WORKDIR /app
COPY src/ .
RUN g++ main.cpp -o cpp-worker
CMD ["./cpp-worker"]