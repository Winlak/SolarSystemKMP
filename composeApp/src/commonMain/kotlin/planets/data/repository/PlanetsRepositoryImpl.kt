package planets.data.repository

import common.Result
import planets.data.service.PlanetsService
import planets.domain.domain.Planet
import planets.domain.repository.PlanetsRepository

class PlanetsRepositoryImpl(
    private val service: PlanetsService,
) : PlanetsRepository {

    override suspend fun getPlanets(): Result<List<Planet>> {
        return try {
            val planets = service.getPlanets()
            if (planets.isEmpty()) {
                Result.Error("No planets found")
            } else {
                Result.Success(planets)
            }
        } catch (e: Exception) {
            Result.Error("Failed to load planets: ${e.message}", e)
        }
    }

    override suspend fun getPlanetById(planetId: Int): Result<Planet> {
        return try {
            val planet = service.getPlanetById(planetId)
            if (planet != null) {
                Result.Success(planet)
            } else {
                Result.Error("Planet not found")
            }
        } catch (e: Exception) {
            Result.Error("Failed to load planet: ${e.message}", e)
        }
    }

}