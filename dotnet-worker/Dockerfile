FROM mcr.microsoft.com/dotnet/sdk:8.0-alpine
WORKDIR /app
COPY . .
RUN dotnet publish -c Release -o out
CMD ["dotnet","out/Worker.dll"]
