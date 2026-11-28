
package com.jericlangco.minikaraokewebsite;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

public class MainActivity extends Activity {

    private static final String WEBSITE_URL =
        "https://jericlangco.github.io/Minikaraoke-Website/";

    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        webView = new WebView(this);
        setContentView(webView);

        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setLoadsImagesAutomatically(true);
        webView.getSettings().setAllowFileAccess(false);

        CookieManager.getInstance().setAcceptCookie(true);

        webView.setWebChromeClient(new WebChromeClient());

        webView.setWebViewClient(new WebViewClient() {

            @Override
            public boolean shouldOverrideUrlLoading(
                WebView view, WebResourceRequest request) {

                Uri uri = request.getUrl();

                if ("https".equalsIgnoreCase(uri.getScheme())
                    && "jericlangco.github.io".equalsIgnoreCase(uri.getHost())) {
                    return false;
                }

                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, uri));
                } catch (Exception e) {
                    Toast.makeText(MainActivity.this,
                        "Unable to open link",
                        Toast.LENGTH_SHORT).show();
                }

                return true;
            }

            @Override
            public void onReceivedSslError(
                WebView view,
                android.webkit.SslErrorHandler handler,
                android.net.http.SslError error) {
                handler.cancel();
            }
        });

        webView.setDownloadListener(new DownloadListener() {
            @Override
            public void onDownloadStart(
                String url,
                String userAgent,
                String contentDisposition,
                String mimeType,
                long contentLength) {

                try {
                    DownloadManager.Request request =
                        new DownloadManager.Request(Uri.parse(url));

                    String filename = URLUtil.guessFileName(
                        url, contentDisposition, mimeType);

                    request.setTitle(filename);
                    request.setDescription(
                        "Downloading from Mini Karaoke Website");

                    request.setNotificationVisibility(
                        DownloadManager.Request
                        .VISIBILITY_VISIBLE_NOTIFY_COMPLETED);

                    request.setDestinationInExternalPublicDir(
                        Environment.DIRECTORY_DOWNLOADS, filename);

                    request.addRequestHeader("User-Agent", userAgent);

                    String cookies =
                        CookieManager.getInstance().getCookie(url);

                    if (cookies != null) {
                        request.addRequestHeader("Cookie", cookies);
                    }

                    DownloadManager manager =
                        (DownloadManager) getSystemService(
                            Context.DOWNLOAD_SERVICE);

                    manager.enqueue(request);

                    Toast.makeText(MainActivity.this,
                        "Download started",
                        Toast.LENGTH_SHORT).show();

                } catch (Exception e) {
                    Toast.makeText(MainActivity.this,
                        "Unable to start download",
                        Toast.LENGTH_LONG).show();
                }
            }
        });

        if (savedInstanceState == null) {
            webView.loadUrl(WEBSITE_URL);
        } else {
            webView.restoreState(savedInstanceState);
        }
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        if (webView != null) {
            webView.saveState(outState);
        }
        super.onSaveInstanceState(outState);
    }

    @Override
    protected void onDestroy() {
        if (webView != null) {
            webView.destroy();
            webView = null;
        }
        super.onDestroy();
    }
}

