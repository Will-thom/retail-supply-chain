from http.server import BaseHTTPRequestHandler, HTTPServer

class SAPMockHandler(BaseHTTPRequestHandler):

    def do_POST(self):
        content_length = int(self.headers['Content-Length'])
        body = self.rfile.read(content_length).decode('utf-8')

        print("Received request:")
        print(body)

        # Resposta fixa (mock SAP)
        response = """
<Response>
    <OrderId>123</OrderId>
    <Status>PROCESSED</Status>
    <Source>SAP</Source>
</Response>
"""

        self.send_response(200)
        self.send_header('Content-type', 'application/xml')
        self.end_headers()
        self.wfile.write(response.encode('utf-8'))

def run():
    server_address = ('', 8085)
    httpd = HTTPServer(server_address, SAPMockHandler)
    print("Mock SAP Service running on port 8085...")
    httpd.serve_forever()

if __name__ == "__main__":
    run()