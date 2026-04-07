import requests
import pandas as pd
from pathlib import Path

project_root = Path(__file__).resolve().parent.parent
raw_dir = project_root / "data" / "raw"
raw_dir.mkdir(parents=True, exist_ok=True)

url = "https://archive-api.open-meteo.com/v1/archive"

params = {
    "latitude": 51.5074,
    "longitude": -0.1278,
    "start_date": "2025-01-01",
    "end_date": "2025-12-31",
    "hourly": "temperature_2m,apparent_temperature,wind_speed_10m,cloud_cover",
    "timezone": "Europe/London"
}

response = requests.get(url, params=params, timeout=30)
response.raise_for_status()

data = response.json()

weather_df = pd.DataFrame(data["hourly"])

print("\nFirst 5 weather rows:")
print(weather_df.head())

print("\nWeather columns:")
print(weather_df.columns.tolist())

print("\nWeather shape:")
print(weather_df.shape)

output_path = raw_dir / "weather_london_2025.csv"
weather_df.to_csv(output_path, index=False)

print(f"\nSaved to: {output_path}")