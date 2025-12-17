CREATE EXTENSION IF NOT EXISTS pgcrypto;

CREATE TABLE countries (
    id UUID PRIMARY KEY,
    name TEXT NOT NULL,
    code CHAR(2) NOT NULL UNIQUE,
    coordinates JSONB NOT NULL
);

INSERT INTO countries (id, name, code, coordinates) VALUES
(
    gen_random_uuid(),
    'France',
    'FR',
    '[
      [
        [
          { "lon": 2.3522, "lat": 48.8566 },
          { "lon": 2.36,   "lat": 48.86   },
          { "lon": 2.37,   "lat": 48.85   }
        ]
      ]
    ]'::jsonb
),
(
    gen_random_uuid(),
    'Germany',
    'DE',
    '[
      [
        [
          { "lon": 13.4050, "lat": 52.5200 },
          { "lon": 13.40,   "lat": 52.52   },
          { "lon": 13.41,   "lat": 52.51   }
        ]
      ]
    ]'::jsonb
),
(
    gen_random_uuid(),
    'Spain',
    'ES',
    '[
      [
        [
          { "lon": -3.7038, "lat": 40.4168 },
          { "lon": -3.70,   "lat": 40.42   },
          { "lon": -3.71,   "lat": 40.41   }
        ]
      ]
    ]'::jsonb
);