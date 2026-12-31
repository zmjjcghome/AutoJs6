// Starts the project in PROJECT_DIR the way the app starts a project (ProjectLauncher applies project.json "useFeatures").
var service = com.taobao.idlefish.y.Idlefish.getInstance().getScriptEngineService();
new com.taobao.idlefish.y.project.ProjectLauncher('PROJECT_DIR').launch(service);
