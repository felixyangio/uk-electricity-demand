# Education Analytics Project (SQL + Python)

## Project Overview

This project analyses education data related to attendance, assessments, and interventions using SQL and Python.

The aim is to identify patterns in school performance, student outcomes, and support demand, and to demonstrate how raw education data can be transformed into structured insights for decision-making.

## Tools and Technologies

- Python
- pandas
- matplotlib
- SQLite
- Jupyter Notebook

## Dataset

This project uses a synthetic dataset created for portfolio purposes.

The dataset includes:

- `schools` — school-level information
- `students` — student demographic and cohort information
- `attendance` — weekly attendance records
- `assessments` — assessment scores across Autumn and Spring terms
- `interventions` — intervention activity records

## Data Model

The project uses a simple analytics model with fact and dimension tables.

### Fact tables

- `attendance`
- `assessments`
- `interventions`

### Dimension tables

- `students`
- `schools`

### Grain

- `attendance`: one row per student per week
- `assessments`: one row per student per subject per assessment date
- `interventions`: one row per intervention record

## Project Structure

```text
education-analytics-sql-python/
├── data/
│   ├── raw/
│   └── processed/
├── docs/
│   └── data_model.md
├── images/
├── notebooks/
│   └── education_analytics.ipynb
├── sql/
│   └── analysis_queries.sql
├── README.md
├── requirements.txt
└── .gitignore
```
