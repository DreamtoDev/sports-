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
		except (MySQLdb.Error, MySQLdb.Warning) as e:
			print(e)
			db.rollback())

with open('giornate.json') as f:
	data = json.load(f)
	
for match in data:
	sql = "INSERT INTO `giornate` (`descrizione`, `tipo`, `roundnumber`, `data`, `squadra1`, `squadra2`) VALUES ('SerieA', 'Campionato', "+ str(match["RoundNumber"]) +", STR_TO_DATE('"+ str(match["DateUtc"]) +"', '%Y-%m-%d %H:%i:%sZ'), '"+ match["HomeTeam"] +"', '"+ match["AwayTeam"] +"')"
	try:
		cursor.execute(sql)
		db.commit()
	except (MySQLdb.Error, MySQLdb.Warning) as e:
		print(e)
		db.rollback()

db.close()