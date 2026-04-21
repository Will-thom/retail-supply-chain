package main
import (
    "fmt"
    "time"
)
func main() {
    fmt.Println("Go Worker started!")
    for { time.Sleep(10 * time.Second) }
}
