/**
 * ストーリークラス
 * <pre>
 * 時間を管理し、タイミングが来たら、スプライトオブジェクトを生成します。
 * </pre>
 */
public class KStorySKK extends KStory {

	/**
	 * コンストラクタ
	 * @param panel KPanel
	 */
	public KStorySKK(KPanel panel) throws Exception{

		// ファイル名を追加し、スーパークラスを呼び出す
		super(panel, "KStorySKK.txt");

	}

	/**
	 * ストーリー呼び出し
	 * @param storyEvent イベント
	 * @param storyParam パラメータ
	 * @return スプライトオブジェクト
	 */
	public Object storyEvent(String storyEvent, String storyParam){

		Object spriteObject = null;

		// Ｓ
		if("S01".equals(storyEvent)){
			spriteObject = new KSpriteS01(super.getKPanel());

		// Ｍ
		}else if("S02".equals(storyEvent)){
			spriteObject = new KSpriteS02(super.getKPanel());

		// Ｈ
		}else if("S03".equals(storyEvent)){
			spriteObject = new KSpriteS03(super.getKPanel());

		// １
		}else if("S04".equals(storyEvent)){
			spriteObject = new KSpriteS04(super.getKPanel());

		// 自機２
		}else if("S10".equals(storyEvent)){
			spriteObject = new KSpriteShip2(super.getKPanel());

		// 敵０１ キラー
		}else if("T01".equals(storyEvent)){
			spriteObject = new KSpriteGroupT01(super.getKPanel(), storyParam);

		// 敵０２ キラー
		}else if("T02".equals(storyEvent)){
			spriteObject = new KSpriteGroupT02(super.getKPanel(), storyParam);

		// 敵０３ 岩
		}else if("T03".equals(storyEvent)){
			spriteObject = new KSpriteGroupT03(super.getKPanel(), storyParam);

		// 敵０４ アスター
		}else if("T04".equals(storyEvent)){
			spriteObject = new KSpriteGroupT04(super.getKPanel());

		// 敵０５ リボ
		}else if("T05".equals(storyEvent)){
			spriteObject = new KSpriteGroupT05(super.getKPanel(), storyParam);

		// 敵０６ トラッカ
		}else if("T06".equals(storyEvent)){
			spriteObject = new KSpriteGroupT06(super.getKPanel(), storyParam);

		// 敵０７ ルーパー
		}else if("T07".equals(storyEvent)){
			spriteObject = new KSpriteGroupT07(super.getKPanel(), storyParam);

		// 敵０８ ピカ
		}else if("T08".equals(storyEvent)){
			spriteObject = new KSpriteGroupT08(super.getKPanel());

		// 敵０９ サイダー
		}else if("T09".equals(storyEvent)){
			spriteObject = new KSpriteGroupT09(super.getKPanel());

		// 敵１１ シンプルブラック
		}else if("T11".equals(storyEvent)){
			spriteObject = new KSpriteGroupT11(super.getKPanel(), storyParam);

		// 敵１２ レッドロック
		}else if("T12".equals(storyEvent)){
			spriteObject = new KSpriteGroupT12(super.getKPanel(), storyParam);

		// 敵１３ クリスタルロック
		}else if("T13".equals(storyEvent)){
			spriteObject = new KSpriteGroupT13(super.getKPanel(), storyParam);

		// 敵１６ DCファイター
		}else if("T16".equals(storyEvent)){
			spriteObject = new KSpriteGroupT16(super.getKPanel(), storyParam);

		// 地面１ スターター
		}else if("J01".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ01(super.getKPanel());

		// 地面２ 基地
		}else if("J02".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ02(super.getKPanel(), storyParam);

		// 地面３ 高速
		}else if("J03".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ03(super.getKPanel(), storyParam);

		// 地面４ きん大陸１
		}else if("J04".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ04(super.getKPanel(), storyParam);

		// 地面５ きん大陸２
		}else if("J05".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ05(super.getKPanel(), storyParam);

		// 地面３１ あき２大陸
		}else if("J31".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ31(super.getKPanel(), storyParam);

		// 地面３２ あき２大陸
		}else if("J32".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ32(super.getKPanel(), storyParam);

		// 地面３３ あき２大陸
		}else if("J33".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ33(super.getKPanel(), storyParam);

		// 地面３４ あき２大陸
		}else if("J34".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ34(super.getKPanel(), storyParam);

		// 地面３５ あき２大陸
		}else if("J35".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ35(super.getKPanel(), storyParam);

		// 地面３６ あき２大陸
		}else if("J36".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ36(super.getKPanel(), storyParam);

		// 地面３７ あき２大陸
		}else if("J37".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ37(super.getKPanel(), storyParam);

		// 地面３８ あき２大陸
		}else if("J38".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ38(super.getKPanel(), storyParam);

		// 地面３９ あき２大陸
		}else if("J39".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ39(super.getKPanel(), storyParam);

		// 地面４０ あき２大陸
		}else if("J40".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ40(super.getKPanel(), storyParam);

		// 地面４１ あき２大陸
		}else if("J41".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ41(super.getKPanel(), storyParam);

		// 地面４２ あき２大陸
		}else if("J42".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ42(super.getKPanel(), storyParam);

		// 地面４３ あき２大陸
		}else if("J43".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ43(super.getKPanel(), storyParam);

		// 地面４４ あき２大陸
		}else if("J44".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ44(super.getKPanel(), storyParam);

		// 地面４５ あき２大陸
		}else if("J45".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ45(super.getKPanel(), storyParam);

		// 地面４６ あき２大陸
		}else if("J46".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ46(super.getKPanel(), storyParam);

		// 地面４７ あき２大陸
		}else if("J47".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ47(super.getKPanel(), storyParam);

		// 地面４８ あき２大陸
		}else if("J48".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ48(super.getKPanel(), storyParam);

		// 地面４９ あき２大陸
		}else if("J49".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ49(super.getKPanel(), storyParam);

		// 地面５０ あき２大陸
		}else if("J50".equals(storyEvent)){
			spriteObject = new KSpriteGroupJ50(super.getKPanel(), storyParam);

		// 洞窟０１
		}else if("K01".equals(storyEvent)){
			spriteObject = new KSpriteGroupK01(super.getKPanel());

		// 洞窟０２
		}else if("K02".equals(storyEvent)){
			spriteObject = new KSpriteGroupK02(super.getKPanel());

		// 洞窟０３
		}else if("K03".equals(storyEvent)){
			spriteObject = new KSpriteGroupK03(super.getKPanel());

		// 洞窟０４
		}else if("K04".equals(storyEvent)){
			spriteObject = new KSpriteGroupK04(super.getKPanel());

		// 洞窟０５
		}else if("K05".equals(storyEvent)){
			spriteObject = new KSpriteGroupK05(super.getKPanel());

		// 洞窟０６
		}else if("K06".equals(storyEvent)){
			spriteObject = new KSpriteGroupK06(super.getKPanel());

		// 洞窟０７
		}else if("K07".equals(storyEvent)){
			spriteObject = new KSpriteGroupK07(super.getKPanel());

		// 洞窟０８
		}else if("K08".equals(storyEvent)){
			spriteObject = new KSpriteGroupK08(super.getKPanel());

		// 洞窟０９
		}else if("K09".equals(storyEvent)){
			spriteObject = new KSpriteGroupK09(super.getKPanel());

		// 洞窟１０
		}else if("K10".equals(storyEvent)){
			spriteObject = new KSpriteGroupK10(super.getKPanel());

		// 洞窟１１
		}else if("K11".equals(storyEvent)){
			spriteObject = new KSpriteGroupK11(super.getKPanel());

		// 洞窟１２
		}else if("K12".equals(storyEvent)){
			spriteObject = new KSpriteGroupK12(super.getKPanel());

		// 地面８０ 恒星 赤い星
		}else if("J80".equals(storyEvent)){
			spriteObject = new KSpriteJ80(super.getKPanel());

		// 地面８１ 恒星 青い星
		}else if("J81".equals(storyEvent)){
			spriteObject = new KSpriteJ81(super.getKPanel());

		// シーン０１ 戦闘シーン
		}else if("X01".equals(storyEvent)){
			spriteObject = new KCanvasX01(super.getKPanel());

		// シーン０２ 地面 高速遠くの地面
		}else if("X02".equals(storyEvent)){
			spriteObject = new KSpriteGroupX02(super.getKPanel(), storyParam);

		// シーン０３ 遠くの敵
		}else if("X03".equals(storyEvent)){
			spriteObject = new KSpriteGroupX03(super.getKPanel());

		// 敵３１ レーザー１
		}else if("T31".equals(storyEvent)){
			spriteObject = new KSpriteGroupT31(super.getKPanel());

		// 敵３２ ドムフライ
		}else if("T32".equals(storyEvent)){
			spriteObject = new KSpriteGroupT32(super.getKPanel());

		// 敵３３ レッド・アイ
		}else if("T33".equals(storyEvent)){
			spriteObject = new KSpriteGroupT33(super.getKPanel());

		// 敵３４ ワーパー
		}else if("T34".equals(storyEvent)){
			spriteObject = new KSpriteGroupT34(super.getKPanel(), storyParam);

		// 敵３５ フェニックス
		}else if("T35".equals(storyEvent)){
			spriteObject = new KSpriteGroupT35(super.getKPanel());

		// 敵４２ 大編隊１
		}else if("T42".equals(storyEvent)){
			spriteObject = new KSpriteGroupT42(super.getKPanel());

		// 敵５１ 旧型戦艦 ゴル （ゴル級）
		}else if("T51".equals(storyEvent)){
			spriteObject = new KSpriteGroupT51(super.getKPanel());

		// 敵５４ ドック
		}else if("T54".equals(storyEvent)){
			spriteObject = new KSpriteGroupT54(super.getKPanel(), storyParam);

		// 敵５５ 架線
		}else if("T55".equals(storyEvent)){
			spriteObject = new KSpriteGroupT55(super.getKPanel(), storyParam);

		// 敵５６ 旧型戦艦 ゴル （ゴル級）
		}else if("T56".equals(storyEvent)){
			spriteObject = new KSpriteGroupT56(super.getKPanel());

		// ステージクリア
		}else if("C01".equals(storyEvent)){
			spriteObject = new KSpriteGroupC01(super.getKPanel());

		// オールクリア
		}else if("C02".equals(storyEvent)){
			spriteObject = new KSpriteGroupC02(super.getKPanel());

		}else{

		} // end if

		// リターン
		return spriteObject;

	} // end storyEvent

}
