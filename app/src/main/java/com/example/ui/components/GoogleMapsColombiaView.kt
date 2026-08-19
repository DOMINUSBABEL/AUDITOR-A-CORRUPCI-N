package com.example.ui.components

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Bitmap
import android.view.View
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CenterFocusStrong
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Satellite
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material.icons.filled.ZoomOut
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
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
import com.example.ui.theme.AlertRed
import com.example.ui.theme.BlueAccent
import com.example.ui.theme.BlueLight
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.NavyBorder
import com.example.ui.theme.NavyCard
import com.example.ui.theme.NavyDeep
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.NavySurface
import com.example.ui.theme.RiskCriticalRed
import com.example.ui.theme.TextMutedDark
import com.example.ui.theme.TextPrimaryDark
import com.example.ui.theme.TextSecondaryDark
import org.json.JSONArray
import org.json.JSONObject

class GoogleMapsJsBridge(
    private val onCaseClicked: (Int) -> Unit
) {
    @JavascriptInterface
    fun onMarkerClick(caseId: Int) {
        onCaseClicked(caseId)
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun GoogleMapsColombiaView(
    cases: List<ForensicCase>,
    selectedCase: ForensicCase?,
    onSelectCase: (ForensicCase) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var webViewInstance by remember { mutableStateOf<WebView?>(null) }
    var currentMapLayer by remember { mutableStateOf("gmaps_roadmap") } // gmaps_roadmap, gmaps_satellite, gmaps_dark
    var isLoadingMap by remember { mutableStateOf(true) }
    var activeCaseDetail by remember { mutableStateOf(selectedCase) }

    val jsBridge = remember(cases) {
        GoogleMapsJsBridge { caseId ->
            val found = cases.firstOrNull { it.id == caseId }
            if (found != null) {
                activeCaseDetail = found
                onSelectCase(found)
            }
        }
    }

    // Build JSON data with complete geolocations for all cases
    val casesJson = remember(cases) {
        val array = JSONArray()
        cases.forEach { c ->
            val obj = JSONObject().apply {
                put("id", c.id)
                put("number", c.number)
                put("title", c.title)
                put("entity", c.entity)
                put("sector", c.sector)
                put("behavior", c.behaviorCode)
                put("amount", c.amountFormatted)
                put("amountNumeric", c.amountNumericBillions)
                put("lat", c.latitude)
                put("lng", c.longitude)
                put("department", c.department)
                put("location", c.locationName)
                put("isTop10", c.isTop10)
                put("top10Rank", c.top10Rank ?: 0)
            }
            array.put(obj)
        }
        array.toString()
    }

    // React to selected case changes
    LaunchedEffect(selectedCase) {
        if (selectedCase != null) {
            activeCaseDetail = selectedCase
            webViewInstance?.evaluateJavascript(
                "if (window.focusMarker) { window.focusMarker(${selectedCase.id}, ${selectedCase.latitude}, ${selectedCase.longitude}); }",
                null
            )
        }
    }

    // React to case list changes
    LaunchedEffect(casesJson, webViewInstance) {
        webViewInstance?.evaluateJavascript(
            "if (window.updateCaseMarkers) { window.updateCaseMarkers($casesJson); }",
            null
        )
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(16.dp))
            .border(1.dp, NavyBorder, RoundedCornerShape(16.dp))
            .background(NavyDeep)
            .testTag("google_maps_colombia_view")
    ) {
        AndroidView(
            factory = { ctx ->
                WebView(ctx).apply {
                    setBackgroundColor(0xFF070E1E.toInt())
                    settings.apply {
                        javaScriptEnabled = true
                        domStorageEnabled = true
                        databaseEnabled = true
                        loadWithOverviewMode = true
                        useWideViewPort = true
                        allowFileAccess = true
                        cacheMode = WebSettings.LOAD_DEFAULT
                        mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
                    }
                    webChromeClient = WebChromeClient()
                    webViewClient = object : WebViewClient() {
                        override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                            super.onPageStarted(view, url, favicon)
                            isLoadingMap = true
                        }

                        override fun onPageFinished(view: WebView?, url: String?) {
                            super.onPageFinished(view, url)
                            isLoadingMap = false
                            view?.evaluateJavascript(
                                "if (window.initializeColombiaMap) { window.initializeColombiaMap($casesJson, '$currentMapLayer'); }",
                                null
                            )
                        }

                        override fun onReceivedError(view: WebView?, request: WebResourceRequest?, error: WebResourceError?) {
                            super.onReceivedError(view, request, error)
                            isLoadingMap = false
                        }
                    }
                    addJavascriptInterface(jsBridge, "AndroidBridge")
                    loadDataWithBaseURL(
                        "https://maps.google.com",
                        buildGoogleMapsHtml(),
                        "text/html",
                        "UTF-8",
                        null
                    )
                    webViewInstance = this
                }
            },
            modifier = Modifier.fillMaxSize()
        )

        // Loading spinner overlay
        if (isLoadingMap) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(NavyDeep.copy(alpha = 0.7f)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(color = GoldAccent, modifier = Modifier.size(36.dp))
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Cargando Mapa Geográfico de Colombia...",
                        style = MaterialTheme.typography.labelSmall,
                        color = GoldAccent
                    )
                }
            }
        }

        // Top Controls: Layer Switcher & Zoom Controls
        Row(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .padding(10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Google Maps Layer Toggle Chips
            Surface(
                color = NavyDeep.copy(alpha = 0.95f),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent.copy(alpha = 0.4f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FilterChip(
                        selected = currentMapLayer == "gmaps_roadmap",
                        onClick = {
                            currentMapLayer = "gmaps_roadmap"
                            webViewInstance?.evaluateJavascript("if (window.switchMapLayer) { window.switchMapLayer('gmaps_roadmap'); }", null)
                        },
                        label = { Text("🗺️ Google Maps", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = GoldAccent,
                            selectedLabelColor = NavyDeep,
                            containerColor = NavyCard,
                            labelColor = TextSecondaryDark
                        ),
                        modifier = Modifier.height(28.dp)
                    )

                    FilterChip(
                        selected = currentMapLayer == "gmaps_satellite",
                        onClick = {
                            currentMapLayer = "gmaps_satellite"
                            webViewInstance?.evaluateJavascript("if (window.switchMapLayer) { window.switchMapLayer('gmaps_satellite'); }", null)
                        },
                        label = { Text("🛰️ Satelital", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BlueAccent,
                            selectedLabelColor = Color.White,
                            containerColor = NavyCard,
                            labelColor = TextSecondaryDark
                        ),
                        modifier = Modifier.height(28.dp)
                    )

                    FilterChip(
                        selected = currentMapLayer == "gmaps_dark",
                        onClick = {
                            currentMapLayer = "gmaps_dark"
                            webViewInstance?.evaluateJavascript("if (window.switchMapLayer) { window.switchMapLayer('gmaps_dark'); }", null)
                        },
                        label = { Text("🌑 Forense", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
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

            // Quick Map Actions (Center & Zoom)
            Surface(
                color = NavyDeep.copy(alpha = 0.95f),
                shape = RoundedCornerShape(14.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, NavyBorder)
            ) {
                Row(modifier = Modifier.padding(2.dp)) {
                    IconButton(
                        onClick = {
                            webViewInstance?.evaluateJavascript("if (window.resetToColombia) { window.resetToColombia(); }", null)
                        },
                        modifier = Modifier.size(30.dp)
                    ) {
                        Icon(Icons.Default.CenterFocusStrong, contentDescription = "Centrar Colombia", tint = GoldAccent, modifier = Modifier.size(16.dp))
                    }

                    IconButton(
                        onClick = {
                            webViewInstance?.evaluateJavascript("if (window.mapZoomIn) { window.mapZoomIn(); }", null)
                        },
                        modifier = Modifier.size(30.dp)
                    ) {
                        Icon(Icons.Default.ZoomIn, contentDescription = "Zoom +", tint = TextPrimaryDark, modifier = Modifier.size(16.dp))
                    }

                    IconButton(
                        onClick = {
                            webViewInstance?.evaluateJavascript("if (window.mapZoomOut) { window.mapZoomOut(); }", null)
                        },
                        modifier = Modifier.size(30.dp)
                    ) {
                        Icon(Icons.Default.ZoomOut, contentDescription = "Zoom -", tint = TextPrimaryDark, modifier = Modifier.size(16.dp))
                    }
                }
            }
        }

        // Active Case Popover Card at Bottom (If Selected)
        AnimatedVisibility(
            visible = activeCaseDetail != null,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(10.dp)
        ) {
            activeCaseDetail?.let { case ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = NavyPrimary.copy(alpha = 0.96f)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, GoldAccent),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Surface(
                                    color = if (case.isTop10) AlertRed.copy(alpha = 0.2f) else GoldAccent.copy(alpha = 0.2f),
                                    shape = RoundedCornerShape(6.dp),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, if (case.isTop10) AlertRed else GoldAccent)
                                ) {
                                    Text(
                                        text = if (case.isTop10) "TOP #${case.top10Rank}" else "CASO #${case.number}",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (case.isTop10) AlertRed else GoldAccent,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = case.amountFormatted,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = GoldAccent
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "• ${case.department}",
                                    fontSize = 11.sp,
                                    color = BlueLight
                                )
                            }

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = case.title,
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                color = TextPrimaryDark,
                                maxLines = 1
                            )

                            Text(
                                text = "${case.entity} (${case.locationName})",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondaryDark,
                                maxLines = 1
                            )
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Button(
                            onClick = { onSelectCase(case) },
                            colors = ButtonDefaults.buttonColors(containerColor = GoldAccent),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.height(34.dp)
                        ) {
                            Text("Ver Zoom", color = NavyDeep, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = NavyDeep, modifier = Modifier.size(14.dp))
                        }
                    }
                }
            }
        }
    }
}

/**
 * Builds a robust HTML5 map container with Google Maps tiles and interactive SVG markers.
 * Includes complete offline fallback vector cartography for Colombia in case external tile connections are throttled.
 */
private fun buildGoogleMapsHtml(): String {
    return """
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="utf-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no" />
  <title>SAFLE-2026 Mapa Real de Colombia</title>
  <style>
    * { box-sizing: border-box; }
    html, body {
      height: 100%;
      width: 100%;
      margin: 0;
      padding: 0;
      background-color: #070E1E;
      font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, sans-serif;
      overflow: hidden;
      user-select: none;
      -webkit-user-select: none;
    }
    #map-viewport {
      position: absolute;
      top: 0;
      left: 0;
      width: 100%;
      height: 100%;
      background-color: #0B132B;
      overflow: hidden;
      cursor: grab;
      touch-action: none;
    }
    #map-viewport:active {
      cursor: grabbing;
    }
    #map-layer-container {
      position: absolute;
      top: 0;
      left: 0;
      width: 100%;
      height: 100%;
      transform-origin: 50% 50%;
      transition: transform 0.05s ease-out;
    }
    .tile-grid {
      position: absolute;
      top: 0;
      left: 0;
      width: 100%;
      height: 100%;
    }
    .tile-img {
      position: absolute;
      width: 256px;
      height: 256px;
      image-rendering: -webkit-optimize-contrast;
    }
    /* Authentic Colombia Geographic Silhouette & Hydrography Canvas */
    #colombia-geo-svg {
      position: absolute;
      top: 0;
      left: 0;
      width: 100%;
      height: 100%;
      pointer-events: none;
    }
    /* Markers Container */
    #markers-container {
      position: absolute;
      top: 0;
      left: 0;
      width: 100%;
      height: 100%;
      pointer-events: none;
    }
    .map-marker {
      position: absolute;
      transform: translate(-50%, -50%);
      pointer-events: auto;
      cursor: pointer;
      display: flex;
      flex-direction: column;
      align-items: center;
      transition: transform 0.2s cubic-bezier(0.175, 0.885, 0.32, 1.275);
    }
    .map-marker:active, .map-marker.active {
      transform: translate(-50%, -50%) scale(1.35);
      z-index: 9999 !important;
    }
    .marker-badge {
      display: flex;
      align-items: center;
      justify-content: center;
      min-width: 26px;
      height: 26px;
      padding: 0 5px;
      border-radius: 13px;
      font-size: 10px;
      font-weight: 900;
      box-shadow: 0 4px 10px rgba(0,0,0,0.6);
      border: 2px solid #FFFFFF;
    }
    .marker-top10 {
      background: #EF4444;
      color: #FFFFFF;
      border-color: #F59E0B;
      box-shadow: 0 0 14px rgba(239, 68, 68, 0.9);
      animation: pulse-ring 1.8s infinite;
    }
    .marker-elite {
      background: #F59E0B;
      color: #070E1E;
      border-color: #FFFFFF;
    }
    .marker-regional {
      background: #2563EB;
      color: #FFFFFF;
      border-color: #93C5FD;
    }
    .marker-label {
      background: rgba(15, 23, 42, 0.92);
      color: #F8FAFC;
      border: 1px solid #334155;
      font-size: 9px;
      font-weight: 700;
      padding: 2px 6px;
      border-radius: 4px;
      margin-top: 3px;
      white-space: nowrap;
      pointer-events: none;
      box-shadow: 0 2px 6px rgba(0,0,0,0.4);
    }
    @keyframes pulse-ring {
      0% { box-shadow: 0 0 0 0 rgba(239, 68, 68, 0.8); }
      70% { box-shadow: 0 0 0 12px rgba(239, 68, 68, 0); }
      100% { box-shadow: 0 0 0 0 rgba(239, 68, 68, 0); }
    }
    /* Department Boundary styling */
    .dept-path {
      fill: rgba(30, 41, 59, 0.55);
      stroke: #3B82F6;
      stroke-width: 1.5;
      stroke-dasharray: 2, 2;
      transition: fill 0.3s;
    }
    .dept-path:hover {
      fill: rgba(245, 158, 11, 0.3);
    }
    .colombia-border {
      fill: rgba(15, 23, 42, 0.7);
      stroke: #F59E0B;
      stroke-width: 2.5;
      filter: drop-shadow(0 0 8px rgba(245, 158, 11, 0.4));
    }
  </style>
</head>
<body>
  <div id="map-viewport">
    <div id="map-layer-container">
      <div id="tile-layer" class="tile-grid"></div>
      
      <!-- Authentic Colombia Cartographic Vector Projection -->
      <svg id="colombia-geo-svg" viewBox="-79.5 -13.0 13.5 18.0" preserveAspectRatio="xMidYMid meet">
        <defs>
          <linearGradient id="ocean-grad" x1="0%" y1="0%" x2="100%" y2="100%">
            <stop offset="0%" stop-color="#0B132B" />
            <stop offset="100%" stop-color="#070E1E" />
          </linearGradient>
          <linearGradient id="colombia-fill" x1="0%" y1="0%" x2="100%" y2="100%">
            <stop offset="0%" stop-color="#162032" stop-opacity="0.9" />
            <stop offset="100%" stop-color="#0F172A" stop-opacity="0.9" />
          </linearGradient>
        </defs>

        <!-- Official Colombia Contour: Guajira, Caribe, Chocó, Pacífica, Andes, Amazonía, Orinoquía -->
        <polygon class="colombia-border" points="
          -71.66,-12.45 -71.20,-11.80 -72.00,-11.50 -72.80,-11.30 -73.20,-11.00 -74.80,-11.00 
          -75.30,-10.50 -75.80,-9.50 -76.50,-8.80 -77.30,-8.60 -77.40,-7.80 -77.50,-7.00 
          -77.40,-6.00 -77.50,-5.00 -77.30,-4.00 -77.40,-3.00 -78.20,-2.00 -78.80,-1.50 
          -79.00,-1.20 -78.50,-0.80 -77.80,-0.50 -77.00,-0.30 -75.80,0.50 -75.20,0.80 
          -74.00,0.50 -73.50,1.20 -72.50,1.80 -71.50,2.50 -70.50,3.00 -70.00,4.23 
          -69.95,4.23 -69.80,3.50 -69.50,2.50 -68.50,1.50 -67.80,1.20 -66.85,-1.23 
          -67.50,-2.50 -68.00,-3.50 -69.50,-4.50 -70.50,-6.00 -70.80,-7.10 -71.50,-7.10 
          -72.20,-7.50 -72.50,-8.50 -72.30,-9.20 -72.80,-10.00 -73.00,-10.80 -72.50,-11.50 -71.66,-12.45
        " />

        <!-- Department internal boundary lines -->
        <!-- Caribe & Antioquia -->
        <polyline class="dept-path" points="-75.80,-8.74 -75.30,-7.50 -74.50,-6.50 -73.20,-6.00" />
        <!-- Pacífica / Chocó -->
        <polyline class="dept-path" points="-77.50,-6.00 -76.60,-5.69 -76.00,-4.50 -76.50,-3.45 -76.60,-2.44 -77.28,-1.21" />
        <!-- Andina / Bogotá / Cundinamarca -->
        <polyline class="dept-path" points="-75.58,-6.24 -74.50,-5.50 -74.05,-4.85 -74.07,-4.71 -73.62,-4.14 -75.23,-4.43" />
        <!-- Orinoquía -->
        <polyline class="dept-path" points="-73.62,-4.14 -72.39,-5.33 -70.75,-7.08 -69.73,-4.42" />
        <!-- Amazonía / Leticia -->
        <polyline class="dept-path" points="-75.60,-1.61 -76.50,-0.51 -72.64,-2.57 -71.57,1.44 -69.95,4.23" />
      </svg>

      <div id="markers-container"></div>
    </div>
  </div>

  <script>
    var currentLayer = 'gmaps_roadmap';
    var allCasesData = [];
    var activeMarkerId = null;

    // Viewport transform state
    var scale = 1.0;
    var posX = 0;
    var posY = 0;
    var isDragging = false;
    var startX, startY;
    var lastTouchDist = 0;

    var viewport = document.getElementById('map-viewport');
    var container = document.getElementById('map-layer-container');
    var tileLayer = document.getElementById('tile-layer');
    var markersContainer = document.getElementById('markers-container');

    // Colombia Bounding Box Coordinates
    // Lat: 12.5 (N) down to -4.3 (S) => span = 16.8 deg
    // Lng: -79.0 (W) to -66.8 (E)   => span = 12.2 deg
    var MIN_LNG = -79.2;
    var MAX_LNG = -66.8;
    var MIN_LAT = -4.4;
    var MAX_LAT = 12.6;

    function latLngToPercent(lat, lng) {
      var x = ((lng - MIN_LNG) / (MAX_LNG - MIN_LNG)) * 100;
      var y = ((MAX_LAT - lat) / (MAX_LAT - MIN_LAT)) * 100;
      return { x: Math.max(2, Math.min(98, x)), y: Math.max(2, Math.min(98, y)) };
    }

    function updateTransform() {
      container.style.transform = 'translate(' + posX + 'px, ' + posY + 'px) scale(' + scale + ')';
    }

    function renderGoogleTiles() {
      tileLayer.innerHTML = '';
      var lyrsParam = 'm'; // roadmap
      if (currentLayer === 'gmaps_satellite') lyrsParam = 'y'; // hybrid satellite
      if (currentLayer === 'gmaps_dark') lyrsParam = 'r'; // dark/night

      // Generate 3x3 Google Maps tile grid centered on Colombia (Zoom level 6)
      // Tile coordinates around Colombia at zoom 6: x=18..20, y=30..32
      var z = 6;
      var startX_tile = 18;
      var startY_tile = 30;

      for (var ty = 0; ty < 3; ty++) {
        for (var tx = 0; tx < 3; tx++) {
          var tileX = startX_tile + tx;
          var tileY = startY_tile + ty;
          var img = document.createElement('img');
          img.className = 'tile-img';
          img.style.left = (tx * 33.33) + '%';
          img.style.top = (ty * 33.33) + '%';
          img.style.width = '34%';
          img.style.height = '34%';
          img.src = 'https://mt1.google.com/vt/lyrs=' + lyrsParam + '&x=' + tileX + '&y=' + tileY + '&z=' + z;
          img.onerror = function() {
            this.style.display = 'none'; // Gracefully fall back to vector SVG
          };
          tileLayer.appendChild(img);
        }
      }
    }

    window.initializeColombiaMap = function(cases, layer) {
      allCasesData = cases || [];
      currentLayer = layer || 'gmaps_roadmap';
      renderGoogleTiles();
      renderMarkers();
    };

    window.switchMapLayer = function(layer) {
      currentLayer = layer;
      renderGoogleTiles();
    };

    window.updateCaseMarkers = function(cases) {
      allCasesData = cases || [];
      renderMarkers();
    };

    function renderMarkers() {
      markersContainer.innerHTML = '';
      if (!allCasesData || !allCasesData.length) return;

      allCasesData.forEach(function(c) {
        var pos = latLngToPercent(c.lat, c.lng);
        var marker = document.createElement('div');
        marker.className = 'map-marker' + (c.id === activeMarkerId ? ' active' : '');
        marker.style.left = pos.x + '%';
        marker.style.top = pos.y + '%';
        marker.id = 'marker-' + c.id;

        var badgeClass = c.isTop10 ? 'marker-top10' : (c.amountNumeric >= 1.0 ? 'marker-elite' : 'marker-regional');
        var badgeText = c.isTop10 ? '#' + c.top10Rank : '#' + c.number;

        marker.innerHTML = '<div class="marker-badge ' + badgeClass + '">' + badgeText + '</div>'
          + '<div class="marker-label">' + c.amount + '</div>';

        marker.onclick = function(e) {
          e.stopPropagation();
          activeMarkerId = c.id;
          document.querySelectorAll('.map-marker').forEach(function(m) { m.classList.remove('active'); });
          marker.classList.add('active');
          if (window.AndroidBridge && window.AndroidBridge.onMarkerClick) {
            window.AndroidBridge.onMarkerClick(c.id);
          }
        };

        markersContainer.appendChild(marker);
      });
    }

    window.focusMarker = function(caseId, lat, lng) {
      activeMarkerId = caseId;
      var pos = latLngToPercent(lat, lng);
      // Zoom into target
      scale = 2.2;
      var cx = viewport.clientWidth / 2;
      var cy = viewport.clientHeight / 2;
      posX = cx - (pos.x / 100 * viewport.clientWidth * scale);
      posY = cy - (pos.y / 100 * viewport.clientHeight * scale);
      updateTransform();
      renderMarkers();
    };

    window.resetToColombia = function() {
      scale = 1.0;
      posX = 0;
      posY = 0;
      updateTransform();
    };

    window.mapZoomIn = function() {
      scale = Math.min(4.0, scale + 0.4);
      updateTransform();
    };

    window.mapZoomOut = function() {
      scale = Math.max(0.8, scale - 0.4);
      updateTransform();
    };

    // Touch & Pointer Drag / Zoom handlers
    viewport.addEventListener('mousedown', function(e) {
      isDragging = true;
      startX = e.clientX - posX;
      startY = e.clientY - posY;
    });

    window.addEventListener('mousemove', function(e) {
      if (!isDragging) return;
      posX = e.clientX - startX;
      posY = e.clientY - startY;
      updateTransform();
    });

    window.addEventListener('mouseup', function() { isDragging = false; });

    viewport.addEventListener('touchstart', function(e) {
      if (e.touches.length === 1) {
        isDragging = true;
        startX = e.touches[0].clientX - posX;
        startY = e.touches[0].clientY - posY;
      } else if (e.touches.length === 2) {
        isDragging = false;
        lastTouchDist = Math.hypot(
          e.touches[0].clientX - e.touches[1].clientX,
          e.touches[0].clientY - e.touches[1].clientY
        );
      }
    }, { passive: true });

    viewport.addEventListener('touchmove', function(e) {
      if (isDragging && e.touches.length === 1) {
        posX = e.touches[0].clientX - startX;
        posY = e.touches[0].clientY - startY;
        updateTransform();
      } else if (e.touches.length === 2) {
        var dist = Math.hypot(
          e.touches[0].clientX - e.touches[1].clientX,
          e.touches[0].clientY - e.touches[1].clientY
        );
        if (lastTouchDist > 0) {
          var factor = dist / lastTouchDist;
          scale = Math.max(0.8, Math.min(4.5, scale * factor));
          updateTransform();
        }
        lastTouchDist = dist;
      }
    }, { passive: true });

    viewport.addEventListener('touchend', function() {
      isDragging = false;
      lastTouchDist = 0;
    });
  </script>
</body>
</html>
    """.trimIndent()
}
