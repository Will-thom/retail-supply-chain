fn main() {
    println!("Rust Worker started!");
    loop { std::thread::sleep(std::time::Duration::from_secs(10)); }
}
