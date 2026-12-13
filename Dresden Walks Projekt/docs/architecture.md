# Architecture and integration agreement (proposed)

## Application flow

MainActivity hosts the shared navigation shell: Map, Filter, Favorites.
Map markers and Filter list items open an attraction detail screen with the
same attraction ID. Detail offers Route and Favorite actions. Favorite groups
can be shown on Map or passed to the route planner.

## Suggested classes (implementation pending)

| Package | Suggested classes |
| --- | --- |
| ui.common | NavigationController |
| ui.map | MapFragment, MapController |
| location | LocationController |
| ui.filter | FilterFragment, AttractionAdapter |
| ui.attraction | AttractionDetailActivity |
| ui.favorites | FavoritesFragment, FavoriteGroupActivity |
| ui.route | RoutePlannerActivity |
| model | Attraction, Category, GeoPoint, FavoriteGroup, WalkingRoute |
| data.local | AppDatabaseHelper, AttractionDao, FavoritesDao |
| data.repository | AttractionRepository, FavoritesRepository |
| data.remote | WalkingRouteClient |
| routing | RoutePlanner |

Suggested layout names: fragment_map.xml, fragment_filter.xml,
fragment_favorites.xml, activity_attraction_detail.xml,
activity_favorite_group.xml, activity_route_planner.xml,
item_attraction.xml, item_favorite_group.xml.

## Shared contracts to agree before coding

- Use one SQLiteOpenHelper and one database, with versioned migrations.
  Task 2 maintains the schema; Task 3 coordinates favorite-related tables.
- Proposed tables: attractions, favorite_groups, favorite_entries.
  Attraction records contain a stable ID, name, category, latitude,
  longitude, description, image reference, address, opening hours, price,
  information source and image source.
- Favorite entries reference attraction IDs, not duplicated attraction data.
  New favorites go into the default group. Preserve that group or define
  explicit deletion behavior before implementing group deletion.
- Proposed repository operations: getAllAttractions(), getAttractionById(id),
  searchAttractions(query, category), getGroups(), getGroupAttractions(groupId),
  addFavorite(attractionId), removeFavorite(attractionId, groupId).
- Use a shared GeoPoint model with latitude and longitude in decimal degrees.
  Adapt to Google Maps LatLng only in the map module. GeoJSON coordinates are
  longitude first; convert them at the walking-route client boundary.
- Use a shared WalkingRoute result containing ordered attraction IDs, polyline
  points, total distance in meters and duration in seconds (when available).
  Routing computes results; Map renders them without calling the route API.
- Use a named Intent extra for attraction ID. Avoid passing whole attraction
  objects between screens; load the current record through the repository.
- Keep HTTP and database work off the UI thread. Handle missing permissions,
  missing location, unavailable network, empty results and route API errors.
- Keep API-key values out of Java, XML and committed resources.

## Recommended integration order

1. Agree shared models, IDs, SQLite schema and repository contracts.
2. Build the shared navigation and map shell, seed data and Filter list.
3. Connect map markers and list items to the same attraction detail screen.
4. Connect favorites and groups to the shared SQLite database.
5. Integrate location and walking route service; display a returned route on Map.
6. Verify custom/recommended routes, group changes, permissions and errors.

These are suggested development boundaries, not completed functionality.
