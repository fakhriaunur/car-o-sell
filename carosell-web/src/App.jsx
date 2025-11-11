import { Car, Filter, Loader2, Plus } from "lucide-react";
import { useEffect, useState } from "react";

// API Configuration
const API_BASE_URL = "http://localhost:8080/api/api/v1/cars";

// Helper component for the loading spinner
function Spinner({ size = "w-5 h-5" }) {
  return (
    <Loader2
      className={`animate-spin ${size}`}
      style={{
        animation: "spin 1s linear infinite",
      }}
    />
  );
}

function App() {
  const [cars, setCars] = useState([]);
  const [filterType, setFilterType] = useState("");
  const [isLoading, setIsLoading] = useState(false);
  const [isCreating, setIsCreating] = useState({
    SPORT: false,
    ELECTRICAL: false,
    TWO_WHEELER: false,
  });
  const [error, setError] = useState(null);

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
      const data = await response.json();
      setCars(data);
    } catch (e) {
      console.error("Error fetching cars:", e);
      setError(e.message);
    } finally {
      setIsLoading(false);
    }
  };

  /**
   * Creates a new car by calling the POST endpoint.
   */
  const createCar = async (carType) => {
    setIsCreating((prev) => ({ ...prev, [carType]: true }));
    setError(null);

    try {
      const response = await fetch(API_BASE_URL, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({ type: carType }),
      });

      if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`);
      }

      // After creating, clear the filter and fetch all cars to show the new one
      setFilterType("");
      if (filterType === "") {
        // If filter was already empty, we need to manually refetch
        fetchCars();
      }
      // Otherwise, the useEffect will trigger the refetch
    } catch (e) {
      console.error("Error creating car:", e);
      setError(e.message);
    } finally {
      setIsCreating((prev) => ({ ...prev, [carType]: false }));
    }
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
              onChange={(e) => setFilterType(e.target.value)}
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
                    {Object.entries(car.parts).map(([key, value]) => (
                      <li key={key}>
                        <strong>{key}:</strong> {String(value)}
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
