package planets.domain.repository

import common.Result
import planets.domain.domain.Planet

interface PlanetsRepository {
    suspend fun getPlanets(): Result<List<Planet>>
    suspend fun getPlanetById(planetId: Int): Result<Planet>
}