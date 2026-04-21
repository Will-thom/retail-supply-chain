FROM rust:1.76-alpine
WORKDIR /app
COPY . .
RUN cargo build --release
CMD ["./target/release/rust_worker"]
