import json
import pymysql

db = pymysql.connect(
	host="localhost",
	user="root",
	password="",
	database="fantacalcio",
	charset="utf8mb4")

cursor = db.cursor()

with open('serieA.json') as f:
	data = json.load(f)

for team in data:
	for player in data[team]:
		sql = "INSERT INTO `calciatore` (`nome`, `squadra`, `ruolo`, `valore`) VALUES ('"+player['nome']+"','"+team+"','"+','.join(player['ruolo'])+"',"+player['valore']+")"
		try:
			cursor.execute(sql)
			db.commit()
		except:
		   db.rollback()

db.close()