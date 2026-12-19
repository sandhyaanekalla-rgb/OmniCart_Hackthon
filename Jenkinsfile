pipeline {
  agent any
  options { timestamps(); ansiColor('xterm') }
  stages {
    stage('Build Java') { steps { dir('ui-selenium-bdd') { sh 'mvn -B clean test' }; dir('api-restassured') { sh 'mvn -B clean test' } } }
    stage('Browser and Python') { steps { dir('ui-playwright-js') { sh 'npm ci && npx playwright install --with-deps chromium && npx playwright test' }; dir('ui-python-pytest') { sh 'python -m pip install -r requirements.txt && pytest -m smoke -v' } } }
    stage('JMeter') { steps { sh 'jmeter -n -t perf-jmeter/omnicart_load_spike.jmx -l perf-jmeter/results.jtl -e -o perf-jmeter/html-report' } }
    stage('ETL and SQL') { steps { dir('etl-sql-validation') { sh 'python etl_load.py && python run_checks.py' } } }
  }
  post { always { archiveArtifacts artifacts: '**/target/**, **/playwright-report/**, **/test-results/**, **/reports/**, perf-jmeter/results.jtl, perf-jmeter/html-report/**, etl-sql-validation/retail_dwh.db', allowEmptyArchive: true } }
}
