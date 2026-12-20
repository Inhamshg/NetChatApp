package com.netchat.app;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.*;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.net.Uri;
import android.os.*;
import android.os.Bundle;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.Glide;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.GenericTypeIndicator;
import com.google.firebase.database.ValueEventListener;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.io.InputStream;
import java.text.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;

public class DetalsActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private String chatKey = "";
	private HashMap<String, Object> map = new HashMap<>();
	private HashMap<String, Object> chat = new HashMap<>();
	private boolean dark = false;
	
	private ArrayList<HashMap<String, Object>> listMap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listChat = new ArrayList<>();
	private ArrayList<String> contas = new ArrayList<>();
	
	private ScrollView vscroll1;
	private LinearLayout linear1;
	private RelativeLayout relativelayout2;
	private LinearLayout linear4;
	private LinearLayout linear_add_members;
	private LinearLayout linear5;
	private ImageView imageview1;
	private LinearLayout linear8;
	private LinearLayout linear3;
	private ImageView imageview3;
	private LinearLayout linear9;
	private ImageView icon_edit_groups;
	private TextView textview1;
	private TextView text_total_member;
	private TextView textview3;
	private TextView text_description;
	private TextView textview5;
	private ImageView imageview2;
	private TextView textview6;
	private TextView text_number_member;
	private ListView listview1;
	
	private DatabaseReference Chat = _firebase.getReference("Chat");
	private ChildEventListener _Chat_child_listener;
	private DatabaseReference Contas = _firebase.getReference("Contas");
	private ChildEventListener _Contas_child_listener;
	private Calendar date = Calendar.getInstance();
	private SharedPreferences data;
	private FirebaseAuth Auth;
	private OnCompleteListener<AuthResult> _Auth_create_user_listener;
	private OnCompleteListener<AuthResult> _Auth_sign_in_listener;
	private OnCompleteListener<Void> _Auth_reset_password_listener;
	private OnCompleteListener<Void> Auth_updateEmailListener;
	private OnCompleteListener<Void> Auth_updatePasswordListener;
	private OnCompleteListener<Void> Auth_emailVerificationSentListener;
	private OnCompleteListener<Void> Auth_deleteUserListener;
	private OnCompleteListener<Void> Auth_updateProfileListener;
	private OnCompleteListener<AuthResult> Auth_phoneAuthListener;
	private OnCompleteListener<AuthResult> Auth_googleSignInListener;
	private Intent intent = new Intent();
	private AlertDialog.Builder Dialog;
	private TimerTask loading;
	private SharedPreferences fordark;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.detals);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		vscroll1 = findViewById(R.id.vscroll1);
		linear1 = findViewById(R.id.linear1);
		relativelayout2 = findViewById(R.id.relativelayout2);
		linear4 = findViewById(R.id.linear4);
		linear_add_members = findViewById(R.id.linear_add_members);
		linear5 = findViewById(R.id.linear5);
		imageview1 = findViewById(R.id.imageview1);
		linear8 = findViewById(R.id.linear8);
		linear3 = findViewById(R.id.linear3);
		imageview3 = findViewById(R.id.imageview3);
		linear9 = findViewById(R.id.linear9);
		icon_edit_groups = findViewById(R.id.icon_edit_groups);
		textview1 = findViewById(R.id.textview1);
		text_total_member = findViewById(R.id.text_total_member);
		textview3 = findViewById(R.id.textview3);
		text_description = findViewById(R.id.text_description);
		textview5 = findViewById(R.id.textview5);
		imageview2 = findViewById(R.id.imageview2);
		textview6 = findViewById(R.id.textview6);
		text_number_member = findViewById(R.id.text_number_member);
		listview1 = findViewById(R.id.listview1);
		data = getSharedPreferences("data", Activity.MODE_PRIVATE);
		Auth = FirebaseAuth.getInstance();
		Dialog = new AlertDialog.Builder(this);
		fordark = getSharedPreferences("darkmode", Activity.MODE_PRIVATE);
		
		linear_add_members.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				data.edit().putString("create", "false").commit();
				intent.putExtra("chat-key", chatKey);
				intent.setClass(getApplicationContext(), UsersActivity.class);
				intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
				startActivity(intent);
			}
		});
		
		imageview3.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				finish();
			}
		});
		
		icon_edit_groups.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				data.edit().putString("chat-key", chatKey).commit();
				intent.setClass(getApplicationContext(), CreateActivity.class);
				intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
				startActivity(intent);
			}
		});
		
		listview1.setOnItemClickListener(new AdapterView.OnItemClickListener() {
			@Override
			public void onItemClick(AdapterView<?> _param1, View _param2, int _param3, long _param4) {
				final int _position = _param3;
				if (!listMap.get((int)_position).get("uid").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					if (contas.contains(listMap.get((int)_position).get("uid").toString())) {
						data.edit().putString("chat-new", "true").commit();
						intent.putExtra("chat-key", listMap.get((int)_position).get("uid").toString().concat(FirebaseAuth.getInstance().getCurrentUser().getUid()));
						intent.setClass(getApplicationContext(), ChatActivity.class);
						intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
						startActivity(intent);
					} else {
						data.edit().putString("chat-new", "true").commit();
						intent.putExtra("chat-key", listMap.get((int)_position).get("uid").toString().concat(FirebaseAuth.getInstance().getCurrentUser().getUid()));
						intent.setClass(getApplicationContext(), ChatActivity.class);
						intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
						startActivity(intent);
					}
				}
			}
		});
		
		listview1.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
			@Override
			public boolean onItemLongClick(AdapterView<?> _param1, View _param2, int _param3, long _param4) {
				final int _position = _param3;
				if (data.getString("admin", "").contains(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					if (!listMap.get((int)_position).get("uid").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
						Dialog.setTitle(listMap.get((int)_position).get("nome").toString());
						Dialog.setMessage("What do you want to do?");
						if (data.getString("admin", "").contains(listMap.get((int)_position).get("uid").toString())) {
							Dialog.setPositiveButton("Remove admin privileges", new DialogInterface.OnClickListener() {
								@Override
								public void onClick(DialogInterface _dialog, int _which) {
									chat = new HashMap<>();
									chat.put("nome", data.getString("nome", ""));
									chat.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
									chat.put("eventos", listMap.get((int)_position).get("nome").toString().concat(" removed from group admin"));
									listChat.add(chat);
									map = new HashMap<>();
									map.put("administradores", data.getString("admin", "").replace(listMap.get((int)_position).get("uid").toString(), ""));
									map.put("recente", FirebaseAuth.getInstance().getCurrentUser().getUid());
									map.put("último", data.getString("nome", ""));
									map.put("msg", "joined the group");
									map.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
									map.put("duração", String.valueOf((long)(date.getTimeInMillis())));
									map.put("data", new SimpleDateFormat("dd").format(date.getTime()).concat("/".concat(new SimpleDateFormat("MM").format(date.getTime()).concat("/".concat(new SimpleDateFormat("yyyy").format(date.getTime()))))));
									map.put("hora", new SimpleDateFormat("hh").format(date.getTime()).concat(":".concat(new SimpleDateFormat("mm").format(date.getTime()))));
									map.put("visto", "false");
									map.put("eventos", listMap.get((int)_position).get("nome").toString().concat("removed from group admin"));
									map.put("mostrar_eventos", "true");
									map.put("mídia", "");
									map.put("chat", new Gson().toJson(listChat));
									Chat.child(chatKey).updateChildren(map);
									data.edit().putString("admin", data.getString("admin", "").replace(listMap.get((int)_position).get("uid").toString(), "")).commit();
									_Update();
								}
							});
						} else {
							Dialog.setPositiveButton("Make admin", new DialogInterface.OnClickListener() {
								@Override
								public void onClick(DialogInterface _dialog, int _which) {
									chat = new HashMap<>();
									chat.put("nome", data.getString("nome", ""));
									chat.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
									chat.put("eventos", listMap.get((int)_position).get("nome").toString().concat(" added as group admin"));
									listChat.add(chat);
									map = new HashMap<>();
									map.put("administradores", data.getString("admin", "").concat(listMap.get((int)_position).get("uid").toString()));
									map.put("recente", FirebaseAuth.getInstance().getCurrentUser().getUid());
									map.put("último", data.getString("nome", ""));
									map.put("msg", "joined the group");
									map.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
									map.put("duração", String.valueOf((long)(date.getTimeInMillis())));
									map.put("data", new SimpleDateFormat("dd").format(date.getTime()).concat("/".concat(new SimpleDateFormat("MM").format(date.getTime()).concat("/".concat(new SimpleDateFormat("yyyy").format(date.getTime()))))));
									map.put("hora", new SimpleDateFormat("hh").format(date.getTime()).concat(":".concat(new SimpleDateFormat("mm").format(date.getTime()))));
									map.put("visto", "false");
									map.put("eventos", listMap.get((int)_position).get("nome").toString().concat("added as group admin"));
									map.put("mostrar_eventos", "true");
									map.put("mídia", "");
									map.put("chat", new Gson().toJson(listChat));
									Chat.child(chatKey).updateChildren(map);
									data.edit().putString("admin", data.getString("admin", "").concat(listMap.get((int)_position).get("uid").toString())).commit();
									_Update();
								}
							});
						}
						Dialog.setNegativeButton("Kaldır", new DialogInterface.OnClickListener() {
							@Override
							public void onClick(DialogInterface _dialog, int _which) {
								chat = new HashMap<>();
								chat.put("nome", data.getString("nome", ""));
								chat.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
								chat.put("eventos", listMap.get((int)_position).get("nome").toString().concat(" removed from the group"));
								listChat.add(chat);
								map = new HashMap<>();
								map.put("banidos", data.getString("banidos", "").concat(listMap.get((int)_position).get("uid").toString()));
								map.put("recente", FirebaseAuth.getInstance().getCurrentUser().getUid());
								map.put("último", data.getString("nome", ""));
								map.put("msg", "joined the group");
								map.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
								map.put("duração", String.valueOf((long)(date.getTimeInMillis())));
								map.put("data", new SimpleDateFormat("dd").format(date.getTime()).concat("/".concat(new SimpleDateFormat("MM").format(date.getTime()).concat("/".concat(new SimpleDateFormat("yyyy").format(date.getTime()))))));
								map.put("hora", new SimpleDateFormat("hh").format(date.getTime()).concat(":".concat(new SimpleDateFormat("mm").format(date.getTime()))));
								map.put("visto", "false");
								map.put("eventos", listMap.get((int)_position).get("nome").toString().concat(" removed from the group"));
								map.put("mostrar_eventos", "true");
								map.put("mídia", "");
								map.put("chat", new Gson().toJson(listChat));
								Chat.child(chatKey).updateChildren(map);
								_ProgresbarShow("Loading...");
								loading = new TimerTask() {
									@Override
									public void run() {
										runOnUiThread(new Runnable() {
											@Override
											public void run() {
												listMap.remove((int)(_position));
												listview1.setAdapter(new Listview1Adapter(listMap));
												((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
												_ProgresbarDimiss();
											}
										});
									}
								};
								_timer.schedule(loading, (int)(2500));
								data.edit().putString("banidos", data.getString("banidos", "").concat(listMap.get((int)_position).get("uid").toString())).commit();
							}
						});
						Dialog.create().show();
					}
				}
				return true;
			}
		});
		
		_Chat_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				try {
					if (_childKey.equals(chatKey)) {
						if (_childValue.containsKey("nome")) {
							textview1.setText(_childValue.get("nome").toString());
							if (!_childValue.get("imagem").toString().equals("")) {
								Glide.with(getApplicationContext()).load(Uri.parse(_childValue.get("imagem").toString())).into(imageview1);
							}
							if (_childValue.get("tipo").toString().equals("privado")) {
								textview3.setText("Private group");
							} else {
								textview3.setText("Public group");
							}
							if (_childValue.get("descrição").toString().equals("")) {
								text_description.setText("No description");
							} else {
								text_description.setText(_childValue.get("descrição").toString());
								text_description.setClickable(true);
								android.text.util.Linkify.addLinks(text_description, android.text.util.Linkify.ALL);
								text_description.setLinkTextColor(Color.parseColor("#FF03A9F4"));
								text_description.setLinksClickable(true);
							}
							data.edit().putString("membros", _childValue.get("membros").toString()).commit();
						}
						if (!_childValue.get("chat").toString().equals("")) {
							listChat = new Gson().fromJson(_childValue.get("chat").toString(), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
						}
					}
					if (_childKey.contains(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
						contas.add(_childKey.replace(FirebaseAuth.getInstance().getCurrentUser().getUid(), ""));
					}
				} catch(Exception _e){
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				try {
					if (_childKey.equals(chatKey)) {
						if (!_childValue.get("chat").toString().equals("")) {
							listChat = new Gson().fromJson(_childValue.get("chat").toString(), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
						}
					}
				} catch(Exception _e){
				}
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Chat.addChildEventListener(_Chat_child_listener);
		
		_Contas_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				try {
					if (data.getString("membros", "").contains(_childValue.get("uid").toString())) {
						if (!data.getString("banidos", "").contains(_childValue.get("uid").toString())) {
							date = Calendar.getInstance();
							map = new HashMap<>();
							map.put("nome", _childValue.get("nome").toString());
							map.put("foto", _childValue.get("foto").toString());
							map.put("email", _childValue.get("email").toString());
							map.put("uid", _childValue.get("uid").toString());
							map.put("tempo", String.valueOf((long)((date.getTimeInMillis() - Double.parseDouble(_childValue.get("tempo").toString())) / (24 * (60 * 60000)))));
							map.put("data", _childValue.get("data").toString());
							map.put("hora", _childValue.get("hora").toString());
							listMap.add(map);
							_SortMap(listMap, "tempo", true, true);
							listview1.setAdapter(new Listview1Adapter(listMap));
							((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
							text_total_member.setText(String.valueOf((long)(listMap.size())).concat(" Members"));
						}
					}
				} catch(Exception _e){
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Contas.addChildEventListener(_Contas_child_listener);
		
		Auth_updateEmailListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_updatePasswordListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_emailVerificationSentListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_deleteUserListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_phoneAuthListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		Auth_updateProfileListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_googleSignInListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		_Auth_create_user_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_Auth_sign_in_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_Auth_reset_password_listener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				
			}
		};
	}
	
	private void initializeLogic() {
		chatKey = getIntent().getStringExtra("chat-key");
		if (data.getString("admin", "").contains(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
			linear_add_members.setVisibility(View.VISIBLE);
			icon_edit_groups.setVisibility(View.VISIBLE);
		} else {
			linear_add_members.setVisibility(View.GONE);
			icon_edit_groups.setVisibility(View.GONE);
		}
	}
	private ProgressDialog prog;
	{
	}
	
	@Override
	public void onStart() {
		super.onStart();
		if (fordark.getString("darkmode", "").equals("true")) {
			dark = true;
			getWindow().setStatusBarColor(0xFF212121);
			Dialog = new
			AlertDialog.Builder(DetalsActivity.this,AlertDialog.THEME_DEVICE_DEFAULT_DARK);
			linear1.setBackgroundColor(0xFF1A1A1A);
			linear_add_members.setBackgroundColor(0xFF212121);
			linear4.setBackgroundColor(0xFF212121);
			linear5.setBackgroundColor(0xFF212121);
			vscroll1.setBackgroundColor(0xFF1A1A1A);
			textview1.setTextColor(0xFFFFFFFF);
			text_description.setTextColor(0xFFFFFFFF);
			text_number_member.setTextColor(0xFFFFFFFF);
			textview5.setTextColor(0xFFEEEEEE);
		} else {
			fordark.edit().putString("darkmode", "false").commit();
			dark = false;
			getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
			getWindow().setStatusBarColor(0xFFFFFFFF);
			Dialog = new
			AlertDialog.Builder(DetalsActivity.this,AlertDialog.THEME_DEVICE_DEFAULT_LIGHT);
			linear1.setBackgroundColor(0xFF9E9E9E);
			linear_add_members.setBackgroundColor(0xFFFFFFFF);
			linear4.setBackgroundColor(0xFFFFFFFF);
			linear5.setBackgroundColor(0xFFFFFFFF);
			vscroll1.setBackgroundColor(0xFF9E9E9E);
			textview1.setTextColor(0xFF000000);
			text_description.setTextColor(0xFF000000);
			text_number_member.setTextColor(0xFF000000);
			textview5.setTextColor(0xFF212121);
		}
	}
	public void _SortMap(final ArrayList<HashMap<String, Object>> _listMap, final String _key, final boolean _isNumber, final boolean _Ascending) {
		final Object _keyObject = _key;
		Collections.sort(_listMap, new Comparator<HashMap<String,Object>>(){
			public int compare(HashMap<String,Object> _compareMap1, HashMap<String,Object> _compareMap2){
				if (_isNumber) {
					int _count1 = Integer.valueOf(_compareMap1.get(_key).toString());
					int _count2 = Integer.valueOf(_compareMap2.get(_key).toString());
					if (_Ascending) {
						return _count1 < _count2 ? -1 : _count1 < _count2 ? 1 : 0;
					} else {
						return _count1 > _count2 ? -1 : _count1 > _count2 ? 1 : 0;
					}
				} else {
					if (_Ascending) {
						return (_compareMap1.get(_key).toString()).compareTo(_compareMap2.get(_key).toString());
					} else {
						return (_compareMap2.get(_key).toString()).compareTo(_compareMap1.get(_key).toString());
					}
				}
			}});
		///Use true or false blocks if sorting number of listmap
	}
	
	
	public void _Update() {
		((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
	}
	
	
	public void _ProgresbarShow(final String _title) {
		prog = new ProgressDialog(DetalsActivity.this);
		prog.setMax(100);
		prog.setMessage(_title);
		prog.setIndeterminate(true);
		prog.setCancelable(false);
		prog.show();
	}
	
	
	public void _ProgresbarDimiss() {
		if(prog != null)
		{
			prog.dismiss();
		}
	}
	
	public class Listview1Adapter extends BaseAdapter {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Listview1Adapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public int getCount() {
			return _data.size();
		}
		
		@Override
		public HashMap<String, Object> getItem(int _index) {
			return _data.get(_index);
		}
		
		@Override
		public long getItemId(int _index) {
			return _index;
		}
		
		@Override
		public View getView(final int _position, View _v, ViewGroup _container) {
			LayoutInflater _inflater = getLayoutInflater();
			View _view = _v;
			if (_view == null) {
				_view = _inflater.inflate(R.layout.layout_list_users, null);
			}
			
			final LinearLayout linear1 = _view.findViewById(R.id.linear1);
			final ImageView imageview1 = _view.findViewById(R.id.imageview1);
			final LinearLayout linear2 = _view.findViewById(R.id.linear2);
			final TextView textview3 = _view.findViewById(R.id.textview3);
			final ImageView imageview2 = _view.findViewById(R.id.imageview2);
			final LinearLayout linear3 = _view.findViewById(R.id.linear3);
			final TextView textview2 = _view.findViewById(R.id.textview2);
			final TextView textview1 = _view.findViewById(R.id.textview1);
			
			imageview1.setImageResource(R.drawable.icon_user_profile);
			textview3.setVisibility(View.GONE);
			imageview2.setVisibility(View.GONE);
			if (data.getString("admin", "").contains(_data.get((int)_position).get("uid").toString())) {
				textview3.setVisibility(View.VISIBLE);
			}
			textview1.setText(_data.get((int)_position).get("nome").toString());
			android.graphics.drawable.GradientDrawable IABHDBA = new android.graphics.drawable.GradientDrawable();
			IABHDBA.setColor(Color.parseColor("#ffffff"));
			IABHDBA.setCornerRadius(100f);
			imageview1.setClipToOutline(true);
			imageview1.setBackground(IABHDBA);
			
			if (_data.get((int)_position).get("foto").toString().equals("")) {
				
			} else {
				Glide.with(getApplicationContext()).load(Uri.parse(_data.get((int)_position).get("foto").toString())).into(imageview1);
			}
			if (Double.parseDouble(_data.get((int)_position).get("tempo").toString()) == 0) {
				textview2.setText("Last seen".concat(_data.get((int)_position).get("hora").toString()));
			} else {
				if (Double.parseDouble(_data.get((int)_position).get("tempo").toString()) < 2) {
					textview2.setText("Last seen yesterday".concat(_data.get((int)_position).get("hora").toString()));
				} else {
					textview2.setText("Last seen".concat(_data.get((int)_position).get("data").toString()));
				}
			}
			if (fordark.getString("darkmode", "").equals("true")) {
				dark = true;
				textview1.setTextColor(0xFFFFFFFF);
			} else {
				fordark.edit().putString("darkmode", "false").commit();
				dark = false;
				textview1.setTextColor(0xFF000000);
			}
			
			return _view;
		}
	}
	
	@Deprecated
	public void showMessage(String _s) {
		Toast.makeText(getApplicationContext(), _s, Toast.LENGTH_SHORT).show();
	}
	
	@Deprecated
	public int getLocationX(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[0];
	}
	
	@Deprecated
	public int getLocationY(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[1];
	}
	
	@Deprecated
	public int getRandom(int _min, int _max) {
		Random random = new Random();
		return random.nextInt(_max - _min + 1) + _min;
	}
	
	@Deprecated
	public ArrayList<Double> getCheckedItemPositionsToArray(ListView _list) {
		ArrayList<Double> _result = new ArrayList<Double>();
		SparseBooleanArray _arr = _list.getCheckedItemPositions();
		for (int _iIdx = 0; _iIdx < _arr.size(); _iIdx++) {
			if (_arr.valueAt(_iIdx))
			_result.add((double)_arr.keyAt(_iIdx));
		}
		return _result;
	}
	
	@Deprecated
	public float getDip(int _input) {
		return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, _input, getResources().getDisplayMetrics());
	}
	
	@Deprecated
	public int getDisplayWidthPixels() {
		return getResources().getDisplayMetrics().widthPixels;
	}
	
	@Deprecated
	public int getDisplayHeightPixels() {
		return getResources().getDisplayMetrics().heightPixels;
	}
}