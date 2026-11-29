import SwiftUI
import UIKit
import WebKit

@main struct ApexGarageApp: App {
 var body: some Scene { WindowGroup { GameView().ignoresSafeArea() } }
}

struct GameView: UIViewRepresentable {
 func makeCoordinator() -> Coordinator { Coordinator() }
 func makeUIView(context: Context) -> WKWebView {
  let config=WKWebViewConfiguration()
  config.websiteDataStore = .default()
  config.allowsInlineMediaPlayback = true
  config.applicationNameForUserAgent = "ApexGarageMobile/1.8.3"
  let view=WKWebView(frame: .zero, configuration: config)
  view.backgroundColor = UIColor(red: 16/255, green: 21/255, blue: 27/255, alpha: 1)
  view.isOpaque = false
  view.scrollView.isScrollEnabled = false
  view.scrollView.contentInsetAdjustmentBehavior = .never
  view.navigationDelegate = context.coordinator
  if let url=Bundle.main.url(forResource: "index", withExtension: "html") {
   view.loadFileURL(url, allowingReadAccessTo: url.deletingLastPathComponent())
  }
  return view
 }
 func updateUIView(_ view: WKWebView, context: Context) {}

 final class Coordinator: NSObject, WKNavigationDelegate {
  func webView(_ webView: WKWebView, decidePolicyFor navigationAction: WKNavigationAction,
               decisionHandler: @escaping (WKNavigationActionPolicy) -> Void) {
   guard let url=navigationAction.request.url else { decisionHandler(.cancel); return }
   if url.isFileURL || url.scheme == "about" { decisionHandler(.allow); return }
   if navigationAction.targetFrame?.isMainFrame != false, url.scheme == "https" {
    UIApplication.shared.open(url)
    decisionHandler(.cancel)
    return
   }
   decisionHandler(url.scheme == "https" ? .allow : .cancel)
  }
 }
}
