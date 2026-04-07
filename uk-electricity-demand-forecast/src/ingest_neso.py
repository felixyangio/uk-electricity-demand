import requests
import pandas as pd
from pathlib import Path

project_root = Path(__file__).resolve().parent.parent
raw_dir = project_root / "data" / "raw"
raw_dir.mkdir(parents=True, exist_ok=True)

url = "https://api.neso.energy/api/3/action/datastore_search"

params = {
    "resource_id": "b2bde559-3455-4021-b179-dfe60c0337b0",  # NESO 2025 demand
    "limit": 5000
}

response = requests.get(url, params=params, timeout=30)
response.raise_for_status()

data = response.json()

print("API success:", data["success"])

records = data["result"]["records"]
df = pd.DataFrame(records)

print("\nFirst 5 rows:")
print(df.head())

print("\nColumns:")
print(df.columns.tolist())

print("\nShape:")
print(df.shape)

output_path = raw_dir / "neso_demand_2025.csv"
df.to_csv(output_path, index=False)

print(f"\nSaved to: {output_path}")