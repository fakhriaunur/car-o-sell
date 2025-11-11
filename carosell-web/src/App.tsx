import { Car, Filter, Loader2, Plus } from "lucide-react";
import React, { useEffect, useState } from "react";
import "./index.css"; // Your existing styles

// --- Type Definitions ---
// These types must match our Spring Boot (carosell-api) models

/**
 * Represents the valid car types.
 * Matches the CarType enum in Java.
 */
export type CarType = "SPORT" | "ELECTRICAL" | "TWO_WHEELER";

/**
 * Represents the Car entity returned from the API.
 * Matches the Car.java POJO.
 */
export interface Car {
  id: number;
  name: string;
  type: CarType;
  parts: Record<string, string>; // Matches Map<String, String>
}

// Type for the 'isCreating' state
type CreatingState = Record<CarType, boolean>;

// --- API Configuration ---
const API_BASE_URL = "http://localhost:8080/api/api/v1/cars";

// --- Components ---

/**
 * A simple, typed loading spinner component.
 */
interface SpinnerProps {
  size?: string;
}
function Spinner({ size = "w-5 h-5" }: SpinnerProps) {
  return (
    <Loader2
      className={`animate-spin ${size}`}
      style={{
        animation: "spin 1s linear infinite",
      }}
    />
  );
}

/**
 * The main application component.
 */
function App() {
  const [cars, setCars] = useState<Car[]>([]);
  const [filterType, setFilterType] = useState<string>(""); // Can be string or CarType
  const [isLoading, setIsLoading] = useState<boolean>(false);
  const [isCreating, setIsCreating] = useState<CreatingState>({
    SPORT: false,
    ELECTRICAL: false,
    TWO_WHEELER: false,
  });
  const [error, setError] = useState<string | null>(null);

  // Fetch cars when the component mounts or filter changes
  useEffect(() => {
    fetchCars();
  }, [filterType]);

  /**
   * Fetches the list of cars from the API, filtering by type if selected.
   */
  const fetchCars = async () => {
    setIsLoading(true);
    setError(null);
    let url = API_BASE_URL;
    if (filterType) {
      url += `?type=${filterType}`;
    }

    try {
      const response = await fetch(url);
      if (!response.ok) {
        throw new Error(
          `HTTP error! status: ${response.status}. Is the backend running?`
        );
      }
      const data: Car[] = await response.json(); // We tell fetch what to expect
      setCars(data);
    } catch (e: unknown) {
      console.error("Error fetching cars:", e);
      if (e instanceof Error) {
        setError(e.message);
      } else {
        setError("An unknown error occurred while fetching cars.");
      }
    } finally {
      setIsLoading(false);
    }
  };

  /**
   * Creates a new car by calling the POST endpoint.
   */
  const createCar = async (carType: CarType) => {
    setIsCreating((prev) => ({ ...prev, [carType]: true }));
    setError(null);

    try {
      const response = await fetch(API_BASE_URL, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({ type: carType }), // Body matches CreateCarRequest.java
      });

      if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`);
      }

      // After creating, clear the filter and fetch all cars
      setFilterType("");
      if (filterType === "") {
        fetchCars(); // Manually refetch if filter was already empty
      }
      // Otherwise, the useEffect hook will trigger the refetch
    } catch (e: unknown) {
      console.error("Error creating car:", e);
      if (e instanceof Error) {
        setError(e.message);
      } else {
        setError("An unknown error occurred while creating the car.");
      }
    } finally {
      setIsCreating((prev) => ({ ...prev, [carType]: false }));
    }
  };

  // Type for the select change event
  const handleFilterChange = (e: React.ChangeEvent<HTMLSelectElement>) => {
    setFilterType(e.target.value);
  };

  return (
    <div className="app-container">
      <header className="app-header">
        <h1>Car-o-Sell</h1>
        <p>
          A "pragmatic yet experimental" full-stack solution for the Finology
          engineering challenge
        </p>
      </header>

      <div className="controls-card">
        <div className="control-section">
          <h2>Create a New Car</h2>
          <div className="button-group">
            <button
              className="btn btn-sport"
              onClick={() => createCar("SPORT")}
              disabled={isCreating.SPORT}
            >
              {isCreating.SPORT ? (
                <Spinner />
              ) : (
                <>
                  <Plus size={18} /> Sport Car
                </>
              )}
            </button>
            <button
              className="btn btn-electrical"
              onClick={() => createCar("ELECTRICAL")}
              disabled={isCreating.ELECTRICAL}
            >
              {isCreating.ELECTRICAL ? (
                <Spinner />
              ) : (
                <>
                  <Plus size={18} /> Electrical
                </>
              )}
            </button>
            <button
              className="btn btn-two-wheeler"
              onClick={() => createCar("TWO_WHEELER")}
              disabled={isCreating.TWO_WHEELER}
            >
              {isCreating.TWO_WHEELER ? (
                <Spinner />
              ) : (
                <>
                  <Plus size={18} /> 2-Wheeler
                </>
              )}
            </button>
          </div>
        </div>
        <div className="control-section">
          <label htmlFor="filterType">Filter by Type</label>
          <div className="select-wrapper">
            <Filter size={18} className="select-icon" />
            <select
              id="filterType"
              value={filterType}
              onChange={handleFilterChange}
            >
              <option value="">All Types</option>
              <option value="SPORT">Sport</option>
              <option value="ELECTRICAL">Electrical</option>
              <option value="TWO_WHEELER">2-Wheeler</option>
            </select>
          </div>
        </div>
      </div>

      <main>
        <h2>Available Cars</h2>
        {error && (
          <div className="error-box">
            <strong>Error:</strong> {error}
          </div>
        )}
        {isLoading ? (
          <div className="loading-box">
            <Spinner size="w-12 h-12" />
            <p>Loading Cars...</p>
          </div>
        ) : (
          <div className="cars-grid">
            {cars.length === 0 && !error && (
              <p className="empty-message">No cars found. Try creating some!</p>
            )}
            {cars.map((car) => (
              <div className="car-card" key={car.id}>
                <div className="car-card-header">
                  <Car
                    size={24}
                    className={`type-icon-${car.type.toLowerCase()}`}
                  />
                  <h3>{car.name}</h3>
                </div>
                <div className="car-card-body">
                  <p className="car-id">
                    ID: {car.id} | Type: <span>{car.type}</span>
                  </p>
                  <h4>Parts:</h4>
                  <ul>
                    {/* We can safely map the record */}
                    {Object.entries(car.parts).map(([key, value]) => (
                      <li key={key}>
                        <strong>{key}:</strong> {value}
                      </li>
                    ))}
                  </ul>
                </div>
              </div>
            ))}
          </div>
        )}
      </main>
    </div>
  );
}

export default App;
