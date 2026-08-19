package com.example.ui.components

import android.annotation.SuppressLint
import android.content.Context
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CenterFocusStrong
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material.icons.filled.ZoomOut
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.data.SafleGeoData
import com.example.model.ForensicCase
import com.example.ui.theme.BlueAccent
import com.example.ui.theme.BlueLight
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.NavyBorder
import com.example.ui.theme.NavyCard
import com.example.ui.theme.NavyDeep
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.NavySurface
import com.example.ui.theme.RiskCriticalRed
import com.example.ui.theme.RiskHighOrange
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextMutedDark
import com.example.ui.theme.TextPrimaryDark
import com.example.ui.theme.TextSecondaryDark
import org.json.JSONArray
import org.json.JSONObject

class MapWebInterface(
    private val onCaseClicked: (Int) -> Unit
) {
    @JavascriptInterface
    fun onMarkerClick(caseId: Int) {
        onCaseClicked(caseId)
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun OpenStreetMapColombiaView(
    cases: List<ForensicCase>,
    selectedCase: ForensicCase?,
    onSelectCase: (ForensicCase) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var webViewInstance by remember { mutableStateOf<WebView?>(null) }
    var currentMapStyle by remember { mutableStateOf("carto_dark") } // carto_dark, osm_standard, positron

    val mapInterface = remember(cases) {
        MapWebInterface { caseId ->
            val found = cases.firstOrNull { it.id == caseId }
            if (found != null) {
                onSelectCase(found)
            }
        }
    }

    // Prepare JSON array of cases for the map
    val casesJsonString = remember(cases) {
        val jsonArray = JSONArray()
        cases.forEach { c ->
            val obj = JSONObject().apply {
                put("id", c.id)
                put("number", c.number)
                put("title", c.title)
                put("entity", c.entity)
                put("sector", c.sector)
                put("behavior", c.behaviorCode)
                put("amount", c.amountFormatted)
                put("lat", c.latitude)
                put("lng", c.longitude)
                put("department", c.department)
                put("location", c.locationName)
                put("isTop10", c.isTop10)
                put("top10Rank", c.top10Rank ?: 0)
            }
            jsonArray.put(obj)
        }
        jsonArray.toString()
    }

    // Effect to focus on selected case if set
    LaunchedEffect(selectedCase, webViewInstance) {
        if (selectedCase != null && webViewInstance != null) {
            val script = "if (window.focusCase) { window.focusCase(${selectedCase.id}, ${selectedCase.latitude}, ${selectedCase.longitude}); }"
            webViewInstance?.evaluateJavascript(script, null)
        }
    }

    // Effect to update map markers when cases list changes
    LaunchedEffect(casesJsonString, webViewInstance) {
        webViewInstance?.let { wv ->
            val script = "if (window.updateMarkers) { window.updateMarkers($casesJsonString); }"
            wv.evaluateJavascript(script, null)
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(16.dp))
            .border(1.dp, NavyBorder, RoundedCornerShape(16.dp))
            .testTag("osm_colombia_view")
    ) {
        AndroidView(
            factory = { ctx ->
                WebView(ctx).apply {
                    settings.javaScriptEnabled = true
                    settings.domStorageEnabled = true
                    settings.loadWithOverviewMode = true
                    settings.useWideViewPort = true
                    settings.allowFileAccess = true
                    webChromeClient = WebChromeClient()
                    webViewClient = object : WebViewClient() {
                        override fun onPageFinished(view: WebView?, url: String?) {
                            super.onPageFinished(view, url)
                            view?.evaluateJavascript("if (window.initMap) { window.initMap($casesJsonString, '$currentMapStyle'); }", null)
                        }
                    }
                    addJavascriptInterface(mapInterface, "AndroidBridge")
                    loadDataWithBaseURL("https://openstreetmap.org", buildLeafletMapHtml(), "text/html", "UTF-8", null)
                    webViewInstance = this
                }
            },
            modifier = Modifier.fillMaxSize()
        )

        // Floating Map Controls Overlay (Top Bar)
        Row(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Map Style Switcher Chips
            Surface(
                color = NavyDeep.copy(alpha = 0.92f),
                shape = RoundedCornerShape(20.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FilterChip(
                        selected = currentMapStyle == "carto_dark",
                        onClick = {
                            currentMapStyle = "carto_dark"
                            webViewInstance?.evaluateJavascript("if (window.setTileLayer) { window.setTileLayer('carto_dark'); }", null)
                        },
                        label = { Text("Forense", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = GoldAccent,
                            selectedLabelColor = NavyDeep,
                            containerColor = NavyCard,
                            labelColor = TextSecondaryDark
                        ),
                        modifier = Modifier.height(28.dp)
                    )

                    FilterChip(
                        selected = currentMapStyle == "osm_standard",
                        onClick = {
                            currentMapStyle = "osm_standard"
                            webViewInstance?.evaluateJavascript("if (window.setTileLayer) { window.setTileLayer('osm_standard'); }", null)
                        },
                        label = { Text("OSM Real", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BlueAccent,
                            selectedLabelColor = NavyDeep,
                            containerColor = NavyCard,
                            labelColor = TextSecondaryDark
                        ),
                        modifier = Modifier.height(28.dp)
                    )

                    FilterChip(
                        selected = currentMapStyle == "positron",
                        onClick = {
                            currentMapStyle = "positron"
                            webViewInstance?.evaluateJavascript("if (window.setTileLayer) { window.setTileLayer('positron'); }", null)
                        },
                        label = { Text("Claro", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BlueLight,
                            selectedLabelColor = NavyDeep,
                            containerColor = NavyCard,
                            labelColor = TextSecondaryDark
                        ),
                        modifier = Modifier.height(28.dp)
                    )
                }
            }

            // Quick Zoom / Center Buttons
            Surface(
                color = NavyDeep.copy(alpha = 0.92f),
                shape = RoundedCornerShape(14.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder)
            ) {
                Row(modifier = Modifier.padding(2.dp)) {
                    IconButton(
                        onClick = {
                            webViewInstance?.evaluateJavascript("if (window.resetView) { window.resetView(); }", null)
                        },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.CenterFocusStrong,
                            contentDescription = "Centrar Colombia",
                            tint = GoldAccent,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    IconButton(
                        onClick = {
                            webViewInstance?.evaluateJavascript("if (window.zoomIn) { window.zoomIn(); }", null)
                        },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ZoomIn,
                            contentDescription = "Zoom In",
                            tint = TextPrimaryDark,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    IconButton(
                        onClick = {
                            webViewInstance?.evaluateJavascript("if (window.zoomOut) { window.zoomOut(); }", null)
                        },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ZoomOut,
                            contentDescription = "Zoom Out",
                            tint = TextPrimaryDark,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }

        // Live Case Counter Badge at Bottom-Left
        Surface(
            color = NavyDeep.copy(alpha = 0.92f),
            shape = RoundedCornerShape(12.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder),
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(12.dp)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(RiskCriticalRed)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "${cases.size} Georeferenciados",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TextPrimaryDark
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "• OpenStreetMap",
                    style = MaterialTheme.typography.labelSmall,
                    color = BlueLight
                )
            }
        }
    }
}

private fun buildLeafletMapHtml(): String {
    return """
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="utf-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no" />
  <title>SAFLE-2026 OpenStreetMap Colombia</title>
  <link rel="stylesheet" href="https://unpkg.com/leaflet@1.9.4/dist/leaflet.css" integrity="sha256-p4NxAoJBhIIN+hmNHrzRCf9tD/miZyoHS5obTRR9BMY=" crossorigin="" />
  <script src="https://unpkg.com/leaflet@1.9.4/dist/leaflet.js" integrity="sha256-20nQCchB9co0qIjJZRGuk2/Z9VM+kNiyxNV1lvTlZBo=" crossorigin=""></script>
  <style>
    html, body, #map {
      height: 100%;
      width: 100%;
      margin: 0;
      padding: 0;
      background: #0B132B;
      font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Helvetica, Arial, sans-serif;
    }
    .leaflet-container {
      background: #0B132B !important;
    }
    /* Custom Pin Styles */
    .custom-pin {
      display: flex;
      align-items: center;
      justify-content: center;
      width: 32px;
      height: 32px;
      border-radius: 50%;
      border: 2px solid #FFFFFF;
      font-weight: 900;
      font-size: 11px;
      color: #0B132B;
      box-shadow: 0 4px 12px rgba(0,0,0,0.6);
      cursor: pointer;
      transition: transform 0.2s ease;
    }
    .custom-pin:hover {
      transform: scale(1.25);
      z-index: 1000 !important;
    }
    .pin-top10 {
      background: #EF4444;
      color: #FFFFFF;
      border-color: #F59E0B;
      box-shadow: 0 0 16px rgba(239, 68, 68, 0.8);
      animation: pulse-red 1.5s infinite;
    }
    .pin-critical {
      background: #F59E0B;
      color: #0B132B;
      border-color: #FFFFFF;
    }
    .pin-high {
      background: #3B82F6;
      color: #FFFFFF;
    }
    @keyframes pulse-red {
      0% { transform: scale(1); box-shadow: 0 0 0 0 rgba(239, 68, 68, 0.7); }
      70% { transform: scale(1.1); box-shadow: 0 0 0 10px rgba(239, 68, 68, 0); }
      100% { transform: scale(1); box-shadow: 0 0 0 0 rgba(239, 68, 68, 0); }
    }
    /* Popup styling */
    .leaflet-popup-content-wrapper {
      background: #1C2541 !important;
      color: #F8FAFC !important;
      border: 1px solid #F59E0B !important;
      border-radius: 12px !important;
      box-shadow: 0 8px 24px rgba(0,0,0,0.7) !important;
      padding: 4px;
    }
    .leaflet-popup-tip {
      background: #1C2541 !important;
      border: 1px solid #F59E0B !important;
    }
    .popup-title {
      font-size: 13px;
      font-weight: 800;
      color: #F59E0B;
      margin-bottom: 4px;
      line-height: 1.2;
    }
    .popup-entity {
      font-size: 11px;
      color: #94A3B8;
      margin-bottom: 6px;
    }
    .popup-amount {
      font-size: 14px;
      font-weight: 900;
      color: #EF4444;
      background: rgba(239,68,68,0.15);
      padding: 3px 8px;
      border-radius: 6px;
      display: inline-block;
      margin-bottom: 6px;
    }
    .popup-badge {
      font-size: 10px;
      font-weight: 700;
      color: #38BDF8;
      background: #0B132B;
      padding: 2px 6px;
      border-radius: 4px;
      display: inline-block;
    }
    .popup-action {
      margin-top: 8px;
      padding: 6px 10px;
      background: #F59E0B;
      color: #0B132B;
      font-size: 11px;
      font-weight: 800;
      border-radius: 6px;
      text-align: center;
      cursor: pointer;
    }
  </style>
</head>
<body>
  <div id="map"></div>

  <script>
    var map;
    var markersLayer;
    var currentTiles;

    var tileLayers = {
      carto_dark: L.tileLayer('https://{s}.basemaps.cartocdn.com/dark_all/{z}/{x}/{y}{r}.png', {
        attribution: '&copy; <a href="https://carto.com/">CARTO</a> &copy; OpenStreetMap',
        maxZoom: 18
      }),
      osm_standard: L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
        attribution: '&copy; <a href="https://openstreetmap.org">OpenStreetMap</a>',
        maxZoom: 18
      }),
      positron: L.tileLayer('https://{s}.basemaps.cartocdn.com/light_all/{z}/{x}/{y}{r}.png', {
        attribution: '&copy; <a href="https://carto.com/">CARTO</a>',
        maxZoom: 18
      })
    };

    window.initMap = function(casesData, styleName) {
      if (map) return;

      map = L.map('map', {
        center: [4.5709, -74.2973], // Center of Colombia
        zoom: 6,
        zoomControl: false,
        attributionControl: false
      });

      var selectedTile = tileLayers[styleName] || tileLayers.carto_dark;
      selectedTile.addTo(map);
      currentTiles = selectedTile;

      markersLayer = L.layerGroup().addTo(map);
      window.updateMarkers(casesData);
    };

    window.setTileLayer = function(styleName) {
      if (!map) return;
      if (currentTiles) {
        map.removeLayer(currentTiles);
      }
      var newTile = tileLayers[styleName] || tileLayers.carto_dark;
      newTile.addTo(map);
      currentTiles = newTile;
    };

    window.updateMarkers = function(cases) {
      if (!markersLayer) return;
      markersLayer.clearLayers();

      if (!cases || !cases.length) return;

      cases.forEach(function(c) {
        var pinClass = c.isTop10 ? 'custom-pin pin-top10' : (c.number <= 20 ? 'custom-pin pin-critical' : 'custom-pin pin-high');
        var pinContent = c.isTop10 ? '#' + c.top10Rank : '#' + c.number;

        var customIcon = L.divIcon({
          className: 'custom-icon-wrapper',
          html: '<div class="' + pinClass + '">' + pinContent + '</div>',
          iconSize: [32, 32],
          iconAnchor: [16, 16],
          popupAnchor: [0, -18]
        });

        var marker = L.marker([c.lat, c.lng], { icon: customIcon });

        var popupHtml = ''
          + '<div class="popup-title">' + c.title + '</div>'
          + '<div class="popup-entity">' + c.entity + ' • <b>' + c.department + '</b> (' + c.location + ')</div>'
          + '<div class="popup-amount">' + c.amount + '</div><br/>'
          + '<div class="popup-badge">Patrón ' + c.behavior + ' • ' + c.sector + '</div>'
          + '<div class="popup-action" onclick="onPinClick(' + c.id + ')">Ver Expediente Completo & Litigio</div>';

        marker.bindPopup(popupHtml);

        marker.on('click', function() {
          if (window.AndroidBridge && window.AndroidBridge.onMarkerClick) {
            window.AndroidBridge.onMarkerClick(c.id);
          }
        });

        markersLayer.addLayer(marker);
      });
    };

    window.focusCase = function(caseId, lat, lng) {
      if (!map) return;
      map.flyTo([lat, lng], 10, { duration: 1.2 });
    };

    window.resetView = function() {
      if (!map) return;
      map.flyTo([4.5709, -74.2973], 6, { duration: 1.0 });
    };

    window.zoomIn = function() {
      if (map) map.zoomIn();
    };

    window.zoomOut = function() {
      if (map) map.zoomOut();
    };

    function onPinClick(caseId) {
      if (window.AndroidBridge && window.AndroidBridge.onMarkerClick) {
        window.AndroidBridge.onMarkerClick(caseId);
      }
    }
  </script>
</body>
</html>
    """.trimIndent()
}
